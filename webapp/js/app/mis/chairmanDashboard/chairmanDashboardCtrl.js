'use strict';

/*
 * Chairman's Dashboard (MIS > Management).
 *
 * One GET (app/chairmanDashboard/data) loads the whole screen. The server decides
 * where each vessel is -- latest noon report, arrival/departure report or the
 * schedule, whichever is newest -- and every port call's status; this controller
 * only renders it: vessel chips, KPI strip, the Leaflet map and the tabs.
 *
 * Leaflet is lazy-loaded here rather than in the route, so if the library files
 * are missing from js/vendor/leaflet the screen still opens and the map area
 * says what to install.
 *
 * Route lines between ports follow a small hand-made sea graph (SEA_NODES below)
 * so legs go round the Arabian peninsula instead of over it. A port further than
 * 4.5 degrees from every node is joined with a straight line.
 */
app.controller('chairmanDashboardCtrl', function($scope, $http, $timeout, $ocLazyLoad, $stateParams, logger) {

    var vm = $scope;
    vm.loading = true;
    vm.d = null;
    vm.sel = null;
    vm.tab = 'teus';
    vm.layers = { route : true, calls : true };
    vm.mapState = 'loading';
    vm.selCall = {};
    vm.vesselMap = {};
    vm.chart = null;

    var STATUS = {
        DONE      : { text : 'Completed',      tone : 'ok',   color : '#639922', solid : true,  rank : 2 },
        DONE_NR   : { text : 'No report',      tone : 'warn', color : '#BA7517', solid : true,  rank : 3 },
        ANCHORAGE : { text : 'At anchorage',   tone : 'info', color : '#378ADD', solid : true,  rank : 6 },
        IN_PORT   : { text : 'In port',        tone : 'info', color : '#378ADD', solid : true,  rank : 6 },
        SCHED_IN  : { text : 'In port (plan)', tone : 'warn', color : '#BA7517', solid : true,  rank : 6 },
        SCHED_OUT : { text : 'Sailed (plan)',  tone : 'warn', color : '#BA7517', solid : true,  rank : 5 },
        NEXT      : { text : 'Next',           tone : 'info', color : '#378ADD', solid : false, rank : 4 },
        UPCOMING  : { text : 'Upcoming',       tone : 'mute', color : '#888780', solid : false, rank : 1 }
    };
    vm.st = function(code) {
        return STATUS[code] || STATUS.UPCOMING;
    };

    vm.isFleet = function() {
        return vm.sel === 'FLEET';
    };
    vm.v = function() {
        return vm.vesselMap[vm.sel] || null;
    };

    // ------------------------------------------------------------------ data

    vm.load = function() {
        vm.loading = true;
        var params = { _ : new Date().getTime() };
        if ($stateParams.asOn) {
            params.asOn = $stateParams.asOn;
        }
        $http.get('app/chairmanDashboard/data', { params : params }).success(function(data) {
            vm.loading = false;
            if (!data || !data.success) {
                logger.logError((data && data.message) || 'Unable to load the dashboard');
                return;
            }
            vm.d = data;
            vm.vesselMap = {};
            angular.forEach(data.vessels, function(v) {
                vm.vesselMap[v.code] = v;
                vm.selCall[v.code] = v.selectedSeq;
            });
            if (!vm.sel || (vm.sel !== 'FLEET' && !vm.vesselMap[vm.sel])) {
                vm.sel = data.vessels.length ? data.vessels[0].code : 'FLEET';
            }
            if (!data.vessels.length && data.message) {
                logger.logError(data.message);
            }
            buildChart();
            initMap();
        }).error(function() {
            vm.loading = false;
            logger.logError('Unable to load the dashboard');
        });
    };

    // ------------------------------------------------------------------ selection

    vm.select = function(code) {
        vm.sel = code;
        buildChart();
        drawMap(true);
    };

    vm.selectCall = function(seq) {
        if (vm.isFleet()) {
            return;
        }
        vm.selCall[vm.sel] = seq;
        drawMap(false);
    };

    vm.setTab = function(t) {
        vm.tab = t;
    };

    vm.toggleLayer = function(name) {
        vm.layers[name] = !vm.layers[name];
        drawMap(false);
    };

    vm.selectedCall = function() {
        var v = vm.v();
        if (!v) {
            return null;
        }
        for (var i = 0; i < v.calls.length; i++) {
            if (v.calls[i].seq === vm.selCall[v.code]) {
                return v.calls[i];
            }
        }
        return null;
    };

    vm.isPassed = function(c) {
        return c.status === 'DONE' || c.status === 'DONE_NR' || c.status === 'SCHED_OUT';
    };
    vm.isActual = function(c) {
        return c.status === 'DONE';
    };

    /* SVG stroke-dasharray for a donut of radius 12. */
    vm.dash = function(pct) {
        var c = 2 * Math.PI * 12;
        var p = Math.max(0, Math.min(100, pct || 0));
        return (Math.round(p / 100 * c * 10) / 10) + ' ' + (Math.round(c * 10) / 10);
    };

    // ------------------------------------------------------------------ TEU chart

    /* Bars of TEUs on board after each call: dark = already on board, light = loaded there,
       dashed outline = still planned. Geometry is in the SVG's 380 x 212 viewBox. */
    function buildChart() {
        var v = vm.v();
        if (!v || !v.calls.length) {
            vm.chart = null;
            return;
        }
        var x0 = 44, x1 = 374, y0 = 14, y1 = 184;
        var max = v.capacity || 0;
        angular.forEach(v.calls, function(c) {
            max = Math.max(max, c.onBoard || 0);
        });
        var step = max > 2500 ? 1000 : (max > 1000 ? 250 : 100);
        var ymax = Math.max(step, Math.ceil(max / step) * step);
        if (ymax === max) {
            ymax += step;
        }
        var Y = function(t) {
            return Math.round((y1 - t / ymax * (y1 - y0)) * 10) / 10;
        };
        var band = (x1 - x0) / v.calls.length;
        var bw = Math.min(26, band * 0.6);
        var ticks = [];
        for (var t = 0; t <= ymax; t += step) {
            ticks.push({ y : Y(t), label : t });
        }
        var bars = [];
        angular.forEach(v.calls, function(c, i) {
            var cx = x0 + band * (i + 0.5);
            var passed = vm.isPassed(c);
            var ob = c.onBoard || 0;
            var load = passed ? (c.loaded || 0) : 0;
            var carried = Math.max(0, ob - load);
            bars.push({
                seq : c.seq, code : c.portCode, cx : Math.round(cx * 10) / 10,
                bandX : Math.round((x0 + band * i + 1) * 10) / 10, bandW : Math.round((band - 2) * 10) / 10,
                x : Math.round((cx - bw / 2) * 10) / 10, w : Math.round(bw * 10) / 10,
                passed : passed, ob : ob,
                darkY : Y(carried), darkH : Math.round((y1 - Y(carried)) * 10) / 10,
                lightY : Y(ob), lightH : Math.round((Y(carried) - Y(ob)) * 10) / 10,
                labelY : Y(ob) - 4
            });
        });
        vm.chart = { x0 : x0, x1 : x1, y0 : y0, y1 : y1, ticks : ticks, bars : bars,
                     capY : v.capacity ? Y(v.capacity) : null, capacity : v.capacity };
    }

    // ------------------------------------------------------------------ sea graph

    /* [lat, lon] of open-sea waypoints. */
    var SEA_NODES = {
        SOK : [29.5, 32.55], GOS : [27.5, 33.95], RSN : [26.8, 34.9], TIR : [27.95, 34.45], AQB : [29.35, 34.95],
        JED : [21.45, 38.9], PZU : [19.65, 37.5], RSM : [18.5, 39.6], HOD : [14.8, 42.4], BAB : [12.55, 43.36],
        DJI : [11.75, 43.35], ADE : [12.55, 45.0], GAE : [13.2, 50.0], SOC : [13.4, 53.6], FAR : [15.0, 52.8],
        SLL : [16.6, 54.0], SHB : [17.4, 56.4], MAD : [18.6, 58.4], HAD : [22.6, 60.2], MCT : [24.0, 58.8],
        SOH : [24.6, 56.9], FUJ : [25.15, 56.6], HRM : [26.55, 56.45], DXB : [25.35, 55.0], PGC : [26.4, 52.5],
        DMM : [26.8, 50.6], KWT : [29.0, 48.8], ASW : [14.0, 58.0], ASC : [16.5, 63.0], ASS : [11.5, 66.0],
        ASN : [19.5, 62.5], KAR : [24.4, 66.6], SAU : [20.6, 69.6], DIU : [20.45, 71.0], KUT : [22.8, 68.75],
        MUN : [22.6, 69.65], NSA : [18.9, 72.7], GOA : [15.4, 73.4], MNG : [12.9, 74.4], COK : [9.95, 76.0],
        TVM : [8.3, 76.6], SIN : [7.4, 77.4], CMB : [6.95, 79.6]
    };
    var SEA_EDGES = ('SOK-GOS GOS-RSN RSN-TIR TIR-AQB RSN-JED JED-PZU JED-RSM PZU-RSM RSM-HOD HOD-BAB BAB-DJI '
        + 'BAB-ADE DJI-ADE ADE-GAE GAE-FAR GAE-SOC FAR-SLL FAR-ASW SLL-SHB SHB-MAD MAD-HAD MAD-ASC HAD-MCT MCT-SOH '
        + 'SOH-FUJ FUJ-HRM HRM-DXB DXB-PGC PGC-DMM DMM-KWT SOC-ASW ASW-ASC ASW-ASS ASS-ASC ASS-COK ASS-SIN ASC-HAD '
        + 'ASC-NSA ASC-SAU HAD-SAU HAD-KUT SAU-KUT KUT-MUN SAU-NSA SAU-DIU DIU-NSA NSA-GOA GOA-MNG MNG-COK COK-TVM '
        + 'TVM-SIN SIN-CMB KUT-ASN SAU-ASN ASN-MAD ASN-ASW ASN-HAD ASN-ASC KAR-HAD KAR-KUT KAR-ASN').split(' ');
    var NODE_REACH_DEG = 4.5;

    function dist(a, b) {
        var dLon = (a[1] - b[1]) * Math.cos((a[0] + b[0]) / 2 * Math.PI / 180);
        return Math.sqrt(dLon * dLon + (a[0] - b[0]) * (a[0] - b[0]));
    }

    var ADJ = {};
    angular.forEach(SEA_NODES, function(p, k) {
        ADJ[k] = [];
    });
    angular.forEach(SEA_EDGES, function(e) {
        var ab = e.split('-');
        var d = dist(SEA_NODES[ab[0]], SEA_NODES[ab[1]]);
        ADJ[ab[0]].push([ ab[1], d ]);
        ADJ[ab[1]].push([ ab[0], d ]);
    });

    var dijkstraCache = {};
    function dijkstra(src) {
        if (dijkstraCache[src]) {
            return dijkstraCache[src];
        }
        var D = {}, P = {}, open = {};
        angular.forEach(SEA_NODES, function(p, k) {
            D[k] = Infinity;
            open[k] = true;
        });
        D[src] = 0;
        for (;;) {
            var u = null;
            for (var k in open) {
                if (open.hasOwnProperty(k) && (u === null || D[k] < D[u])) {
                    u = k;
                }
            }
            if (u === null || D[u] === Infinity) {
                break;
            }
            delete open[u];
            angular.forEach(ADJ[u], function(e) {
                if (D[u] + e[1] < D[e[0]]) {
                    D[e[0]] = D[u] + e[1];
                    P[e[0]] = u;
                }
            });
        }
        return (dijkstraCache[src] = { D : D, P : P });
    }

    function nodePath(src, dst) {
        var P = dijkstra(src).P, out = [ dst ], c = dst;
        while (c !== src && P[c] !== undefined) {
            c = P[c];
            out.push(c);
        }
        return c === src ? out.reverse() : null;
    }

    function nearestNode(p) {
        var best = null, bd = Infinity;
        angular.forEach(SEA_NODES, function(n, k) {
            var d = dist(p, n);
            if (d < bd) {
                bd = d;
                best = k;
            }
        });
        return bd <= NODE_REACH_DEG ? best : null;
    }

    /*
     * Sea route between two [lat, lon] points. A port joins the graph at its nearest
     * node; a ship at sea (fromSea) joins at whichever node gives the shortest way on,
     * so a vessel already past a waypoint is not sent back to it.
     */
    function seaRoute(a, b, fromSea) {
        var nb = nearestNode(b);
        if (!nb || dist(a, b) < 0.3) {
            return [ a, b ];
        }
        var start = null;
        if (fromSea) {
            var D = dijkstra(nb).D, best = Infinity;
            angular.forEach(SEA_NODES, function(n, k) {
                var cost = dist(a, n) + D[k];
                if (dist(a, n) <= NODE_REACH_DEG && cost < best) {
                    best = cost;
                    start = k;
                }
            });
        } else {
            start = nearestNode(a);
        }
        if (!start) {
            return [ a, b ];
        }
        var path = nodePath(start, nb);
        if (!path) {
            return [ a, b ];
        }
        var out = [ a ];
        angular.forEach(path, function(k) {
            out.push(SEA_NODES[k]);
        });
        out.push(b);
        return out;
    }

    // ------------------------------------------------------------------ map

    /*
     * Background = plain land on sea, no country borders and no outside tile server:
     * Natural Earth 1:50m land polygons (public domain) drawn by Leaflet itself, plus a
     * light lat/long grid and a few region names.
     */
    var LAND_URL = 'js/vendor/naturalearth/ne_50m_land.json';

    /* [label, lat, lon, is sea, rotation in degrees] */
    var REGION_LABELS = [
        [ 'Saudi Arabia', 23.8, 45.0 ], [ 'Yemen', 15.7, 47.6 ], [ 'Oman', 21.0, 56.4 ], [ 'Iran', 30.5, 55.5 ],
        [ 'Iraq', 32.8, 43.8 ], [ 'Pakistan', 27.8, 67.5 ], [ 'India', 21.5, 77.8 ], [ 'Egypt', 26.5, 30.0 ],
        [ 'Sudan', 16.8, 31.5 ], [ 'Ethiopia', 9.0, 39.5 ], [ 'Somalia', 6.5, 46.2 ],
        [ 'Arabian Sea', 14.5, 64.0, true ], [ 'Red Sea', 20.2, 38.6, true, 58 ], [ 'Gulf of Aden', 12.4, 48.3, true ],
        [ 'Gulf of Oman', 24.7, 59.6, true, 30 ], [ 'Persian Gulf', 27.0, 51.3, true, 30 ],
        [ 'Indian Ocean', 4.5, 70.0, true ], [ 'Bay of Bengal', 15.0, 88.0, true ]
    ];

    var map = null, overlay = null, lastFit = null;

    function initMap() {
        if (map) {
            drawMap(true);
            return;
        }
        if (vm.mapState === 'missing') {
            return;
        }
        $ocLazyLoad.load([ 'js/vendor/leaflet/leaflet.css', 'js/vendor/leaflet/leaflet.js' ]).then(function() {
            if (!window.L || !window.L.map) {
                vm.mapState = 'missing';
                return;
            }
            $timeout(function() {
                createMap();
                drawMap(true);
            });
        }, function() {
            vm.mapState = 'missing';
        });
    }

    function createMap() {
        var el = document.getElementById('cdMap');
        if (!el || map) {
            return;
        }
        // No credit line on the map (user's choice): Leaflet's licence keeps its notice in
        // leaflet.js itself and Natural Earth is public domain, so neither needs one here.
        map = L.map(el, { zoomControl : false, attributionControl : false, minZoom : 3, maxZoom : 9,
                          maxBounds : [ [ -45, -10 ], [ 70, 150 ] ], maxBoundsViscosity : 0.8 });
        map.createPane('cdGrid').style.zIndex = 210;
        map.createPane('cdLand').style.zIndex = 220;
        map.createPane('cdLabels').style.zIndex = 230;
        map.getPane('cdLabels').style.pointerEvents = 'none';
        drawBackground();
        L.control.zoom({ position : 'topleft' }).addTo(map);
        var FitControl = L.Control.extend({
            options : { position : 'topleft' },
            onAdd : function() {
                var box = L.DomUtil.create('div', 'leaflet-bar cd-fit');
                var a = L.DomUtil.create('a', '', box);
                a.href = '#';
                a.title = 'Fit to view';
                a.setAttribute('role', 'button');
                a.innerHTML = '&#x2922;';
                L.DomEvent.disableClickPropagation(box);
                L.DomEvent.on(a, 'click', function(e) {
                    L.DomEvent.preventDefault(e);
                    if (lastFit) {
                        fitTo(lastFit);
                    }
                });
                return box;
            }
        });
        new FitControl().addTo(map);
        overlay = L.layerGroup().addTo(map);
        vm.mapState = 'ready';
        $scope.$on('$destroy', function() {
            if (map) {
                map.remove();
                map = null;
            }
        });
    }

    /* Grid, land and region names -- drawn once; the vessel layers go above them. */
    function drawBackground() {
        var grid = { pane : 'cdGrid', color : '#b8cde0', weight : 0.6, opacity : 0.8, interactive : false };
        for (var lat = -40; lat <= 70; lat += 10) {
            L.polyline([ [ lat, -10 ], [ lat, 150 ] ], grid).addTo(map);
        }
        for (var lon = -10; lon <= 150; lon += 10) {
            L.polyline([ [ -45, lon ], [ 70, lon ] ], grid).addTo(map);
        }
        angular.forEach(REGION_LABELS, function(r) {
            var rot = r[4] ? ' rotate(' + r[4] + 'deg)' : '';
            L.marker([ r[1], r[2] ], {
                pane : 'cdLabels', interactive : false, keyboard : false,
                icon : L.divIcon({ className : 'cd-region' + (r[3] ? ' cd-region-sea' : ''), iconSize : [ 0, 0 ],
                                   html : '<span style="transform: translate(-50%, -50%)' + rot + '">' + esc(r[0]) + '</span>' })
            }).addTo(map);
        });
        $http.get(LAND_URL, { cache : true }).success(function(geo) {
            if (!map || !geo || !geo.type) {
                vm.landMissing = true;
                return;
            }
            L.geoJSON(geo, {
                pane : 'cdLand', interactive : false, renderer : L.canvas({ pane : 'cdLand', padding : 0.5 }),
                style : { color : '#b7c2ce', weight : 0.8, fillColor : '#f6f4ef', fillOpacity : 1 }
            }).addTo(map);
        }).error(function() {
            vm.landMissing = true;
        });
    }

    function fitTo(points) {
        if (!map || !points.length) {
            return;
        }
        if (points.length === 1) {
            map.setView(points[0], 6);
            return;
        }
        map.fitBounds(L.latLngBounds(points), { padding : [ 50, 50 ], maxZoom : 7 });
    }

    function hasPos(o) {
        return o && o.lat !== null && o.lat !== undefined && o.lon !== null && o.lon !== undefined;
    }

    function line(points, style) {
        var s = {
            done : { color : '#378ADD', weight : 3, opacity : 0.9 },
            cur  : { color : '#378ADD', weight : 2.5, opacity : 0.9, dashArray : '8 6' },
            unc  : { color : '#BA7517', weight : 2.5, opacity : 0.95, dashArray : '2 6' },
            up   : { color : '#5F5E5A', weight : 2, opacity : 0.75, dashArray : '6 6' },
            trk  : { color : '#1D9E75', weight : 2.5, opacity : 0.9 }
        }[style];
        s.interactive = false;
        overlay.addLayer(L.polyline(points, s));
    }

    function esc(s) {
        return String(s === null || s === undefined ? '' : s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
    }

    /*
     * shift = [dx, dy] in pixels moves the drawn icon (and where its label opens) off the
     * exact position -- used when two vessels or a vessel and a port marker coincide.
     */
    function vesselIcon(v, dim, big, shift) {
        var html, size, cls = 'cd-vicon' + (dim ? ' cd-dim' : '');
        var dx = shift ? shift[0] : 0, dy = shift ? shift[1] : 0;
        if (v.source === 'NOON' && v.state === 'AT_SEA' && v.course !== null && v.course !== undefined) {
            size = 24;
            html = '<svg width="24" height="24" viewBox="-12 -12 24 24"><path transform="rotate(' + v.course
                + ')" d="M0,-10 L6,7 L0,3.5 L-6,7 Z" fill="#1D9E75" stroke="#fff" stroke-width="1.5" stroke-linejoin="round"/></svg>';
        } else if (v.source === 'NOON') {
            size = 16;
            html = '<svg width="16" height="16" viewBox="-8 -8 16 16"><circle r="6" fill="#1D9E75" stroke="#fff" stroke-width="2"/></svg>';
        } else {
            size = big ? 34 : 18;
            var r = big ? 15 : 7;
            html = '<svg width="' + size + '" height="' + size + '" viewBox="-' + size / 2 + ' -' + size / 2 + ' ' + size + ' ' + size
                + '"><circle r="' + r + '" fill="' + (big ? 'none' : '#fff') + '" stroke="#BA7517" stroke-width="2.5" stroke-dasharray="4 3"/>'
                + (big ? '' : '<circle r="2.8" fill="#BA7517"/>') + '</svg>';
        }
        return L.divIcon({ className : cls, html : html, iconSize : [ size, size ],
                           iconAnchor : [ size / 2 - dx, size / 2 - dy ], tooltipAnchor : [ dx, dy ] });
    }

    function vesselTip(v) {
        return '<b>' + esc(v.name) + '</b><br>' + esc(v.mapLabel);
    }

    function onSelectVessel(code) {
        return function() {
            $scope.$apply(function() {
                vm.select(code);
            });
        };
    }

    function lastDepartedIdx(v) {
        var idx = -1;
        angular.forEach(v.calls, function(c, i) {
            if (c.atd) {
                idx = i;
            }
        });
        return idx;
    }

    function drawMap(fit) {
        if (!map || !vm.d) {
            return;
        }
        overlay.clearLayers();
        var points = vm.isFleet() ? drawFleet() : drawVessel(vm.v());
        lastFit = points;
        if (fit) {
            fitTo(points);
        }
        $timeout(function() {
            if (map) {
                map.invalidateSize();
            }
        });
    }

    function drawFleet() {
        var points = [], ports = {}, placed = [];
        angular.forEach(vm.d.vessels, function(v) {
            angular.forEach(v.calls, function(c) {
                if (hasPos(c) && !ports[c.lat + ',' + c.lon]) {
                    ports[c.lat + ',' + c.lon] = c;
                }
            });
        });
        angular.forEach(ports, function(c) {
            overlay.addLayer(L.circleMarker([ c.lat, c.lon ], { radius : 3, color : '#5F5E5A', weight : 1, fillColor : '#5F5E5A', fillOpacity : 0.9 })
                .bindTooltip(esc(c.portName), { direction : 'top', offset : [ 0, -4 ], className : 'cd-tt-port' }));
        });
        angular.forEach(vm.d.vessels, function(v) {
            if (!hasPos(v)) {
                return;
            }
            var pos = [ v.lat, v.lon ];
            var dep = lastDepartedIdx(v);
            var from = dep >= 0 && hasPos(v.calls[dep]) ? [ v.calls[dep].lat, v.calls[dep].lon ] : null;
            if (v.track && v.track.length) {
                line((from ? [ from ] : []).concat(v.track), 'trk');
                angular.forEach(v.track.slice(0, v.source === 'NOON' ? -1 : v.track.length), function(p) {
                    overlay.addLayer(L.circleMarker(p, { radius : 2.5, color : '#1D9E75', weight : 1, fillColor : '#1D9E75', fillOpacity : 1, interactive : false }));
                });
                points = points.concat(v.track);
            }
            if (v.source !== 'NOON') {
                var atSea = !!(v.track && v.track.length);
                var start = atSea ? v.track[v.track.length - 1] : from;
                if (start && dist(start, pos) > 0.05) {
                    line(seaRoute(start, pos, atSea), 'unc');
                }
            }
            var crowded = false;
            angular.forEach(placed, function(p) {
                if (dist(p, pos) < 0.25) {
                    crowded = true;
                }
            });
            placed.push(pos);
            var m = L.marker(pos, { icon : vesselIcon(v, false, false, crowded ? [ -16, 14 ] : null), zIndexOffset : 1000, keyboard : false })
                .bindTooltip(vesselTip(v), { permanent : true, direction : crowded ? 'left' : 'right', offset : [ crowded ? -12 : 12, 0 ],
                                             className : 'cd-tt-vessel', interactive : true })
                .on('click', onSelectVessel(v.code));
            overlay.addLayer(m);
            points.push(pos);
            if (v.nextSeq !== null && v.nextSeq !== undefined) {
                angular.forEach(v.calls, function(c) {
                    if (c.seq === v.nextSeq && hasPos(c)) {
                        points.push([ c.lat, c.lon ]);
                    }
                });
            }
        });
        return points;
    }

    function drawVessel(v) {
        var points = [];
        if (!v) {
            return points;
        }
        angular.forEach(vm.d.vessels, function(o) {
            if (o.code !== v.code && hasPos(o)) {
                overlay.addLayer(L.marker([ o.lat, o.lon ], { icon : vesselIcon(o, true, false), keyboard : false })
                    .bindTooltip(esc(o.name), { direction : 'top', className : 'cd-tt-port' })
                    .on('click', onSelectVessel(o.code)));
            }
        });

        var calls = v.calls, dep = lastDepartedIdx(v);
        var vpos = hasPos(v) ? [ v.lat, v.lon ] : null;
        if (vm.layers.route) {
            for (var i = 0; i < calls.length - 1; i++) {
                var a = calls[i], b = calls[i + 1];
                if (!hasPos(a) || !hasPos(b)) {
                    continue;
                }
                var pa = [ a.lat, a.lon ], pb = [ b.lat, b.lon ];
                var track = i === dep && v.track ? v.track : [];
                var bs = b.status;
                if (i === dep && v.source === 'NOON' && v.state === 'AT_SEA' && vpos && (bs === 'NEXT' || bs === 'UPCOMING')) {
                    line([ pa ].concat(track.length ? track : [ vpos ]), 'done');
                    line(seaRoute(vpos, pb, true), 'cur');
                } else if (bs === 'DONE' || bs === 'DONE_NR' || bs === 'ANCHORAGE' || bs === 'IN_PORT') {
                    if (track.length) {
                        line([ pa ].concat(track).concat([ pb ]), 'done');
                    } else {
                        line(seaRoute(pa, pb, false), 'done');
                    }
                } else if (bs === 'SCHED_IN' || bs === 'SCHED_OUT') {
                    if (track.length) {
                        line([ pa ].concat(track), 'done');
                        line(seaRoute(track[track.length - 1], pb, true), 'unc');
                    } else {
                        line(seaRoute(pa, pb, false), 'unc');
                    }
                } else {
                    line(seaRoute(pa, pb, false), 'up');
                }
            }
        }

        var groups = {}, order = [];
        angular.forEach(calls, function(c) {
            if (!hasPos(c)) {
                return;
            }
            var key = c.lat + ',' + c.lon;
            if (!groups[key]) {
                groups[key] = { pos : [ c.lat, c.lon ], calls : [] };
                order.push(key);
            }
            groups[key].calls.push(c);
            points.push([ c.lat, c.lon ]);
        });
        var selSeq = vm.selCall[v.code];
        if (vm.layers.calls) {
            angular.forEach(order, function(key) {
                var g = groups[key];
                var top = g.calls[0];
                angular.forEach(g.calls, function(c) {
                    if (vm.st(c.status).rank >= vm.st(top.status).rank) {
                        top = c;
                    }
                });
                var st = vm.st(top.status);
                var text = g.calls.map(function(c) {
                    return c.seq;
                }).join('·');
                var codes = [];
                angular.forEach(g.calls, function(c) {
                    if (codes.indexOf(c.portCode) < 0) {
                        codes.push(c.portCode);
                    }
                });
                var isSel = g.calls.some(function(c) {
                    return c.seq === selSeq;
                });
                var w = g.calls.length > 1 ? text.length * 7 + 12 : 20;
                var style = st.solid ? 'background:' + st.color + ';color:#fff;border-color:#fff'
                    : 'background:#fff;color:' + st.color + ';border-color:' + st.color;
                var icon = L.divIcon({
                    className : 'cd-picon' + (isSel ? ' cd-picon-sel' : ''),
                    html : '<span style="' + style + ';min-width:' + w + 'px">' + esc(text) + '</span>',
                    iconSize : [ w, 20 ], iconAnchor : [ w / 2, 10 ]
                });
                var selCallObj = null;
                angular.forEach(g.calls, function(c) {
                    if (c.seq === selSeq) {
                        selCallObj = c;
                    }
                });
                var tip = selCallObj ? '<b>' + esc(selCallObj.portName) + ' · call ' + selCallObj.seq + '</b><br>' + esc(callLine(selCallObj))
                    : esc(codes.join(' / '));
                var m = L.marker(g.pos, { icon : icon, zIndexOffset : isSel ? 900 : 500, keyboard : false })
                    .bindTooltip(tip, { permanent : true, direction : 'right', offset : [ w / 2 + 4, 0 ],
                                        className : selCallObj ? 'cd-tt-callout' : 'cd-tt-code' })
                    .on('click', (function(seq) {
                        return function() {
                            $scope.$apply(function() {
                                vm.selectCall(seq);
                            });
                        };
                    })(selCallObj ? selCallObj.seq : top.seq));
                overlay.addLayer(m);
            });
        }

        if (vpos) {
            var big = v.source !== 'NOON';
            var shift = null;
            if (!big) {
                angular.forEach(groups, function(g) {
                    if (dist(g.pos, vpos) < 0.12) {
                        shift = [ -16, 14 ];
                    }
                });
            }
            overlay.addLayer(L.marker(vpos, { icon : vesselIcon(v, false, big, shift), zIndexOffset : 1000, keyboard : false, interactive : false })
                .bindTooltip(vesselTip(v), { permanent : true, direction : 'left', offset : [ big ? -18 : -12, 0 ], className : 'cd-tt-vessel' }));
            points.push(vpos);
        }
        if (v.track) {
            points = points.concat(v.track);
        }
        return points;
    }

    function callLine(c) {
        switch (c.status) {
        case 'DONE':
            return 'Sailed ' + (c.atd || '');
        case 'DONE_NR':
            return 'No arrival or departure report';
        case 'ANCHORAGE':
            return 'Waiting at anchorage';
        case 'IN_PORT':
            return 'In port' + (c.etd ? ' · ETD ' + c.etd : '');
        case 'SCHED_IN':
            return 'In port by schedule · ETD ' + (c.etd || '');
        case 'SCHED_OUT':
            return 'Sailed by schedule ' + (c.etd || '');
        default:
            return 'ETA ' + (c.eta || '');
        }
    }
    vm.callLine = callLine;

    vm.load();
});
