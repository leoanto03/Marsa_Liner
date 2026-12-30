'use strict';
app.controller('VoyageEstimation', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,$stateParams,
        $modal, utilsService, $state, $filter,$controller,$timeout) {
    $scope.pageCounters = [ 3, 5, 10, 20, 30, 40, 100 ];
    $scope.itemsByPage = 150;
        $scope.isEdit=false;
    $scope.isView=false;
    $scope.aCommtotal =0
        $scope.brkgtotal =0
        $scope.linerTermstotal = 0;
        $scope.temp = 0;
        $scope.parameter = 0;
        
        $scope.frtTaxtotal =0;



 $scope.tabs = [
                   {title:"VOYAGE COST - P&L", active: true},
                   {title:"MODEL SHIP", active:false, disabled: true}

    ];

 /* Matrix row / column holding cargo carried between ports the rotation never listed. */
 $scope.UNPLANNED_KEY = 'OTHERS';
 $scope.hasUnplanned = false;
 $scope.actualsInfo = {};
  
 $scope.vesselSummary = {
		  vlsoSea: 0,
	        vlsoPort: 0,
	        mgoSea: 0,
	        mgoPort: 0,
	        gp1: 100000,
	        gp2: 250000,
	        gp3: 500000,
	        gp4: 750000,
	        gp5: 1000000,
	        serviceType: 'OWN'
 };

 /* The five target G.P levels, in ladder order - every level is editable. */
 /* Target G.P ladder: 100,000 to 1,000,000 in steps of 100,000 (fixed, 27-Oct-2026).
    gp1..gp5 are still saved as they were, but nothing reads them any more. */
 $scope.gpLevels = [100000, 200000, 300000, 400000, 500000, 600000, 700000, 800000, 900000, 1000000];

 $scope.serviceTypes = [
     { id: 'OWN', text: 'Own' },
     { id: 'JV', text: 'JV' },
     { id: 'SLOT_SWAP', text: 'Slot swap' }
 ];

 /* service, status and date of the voyage on screen - read with the actuals */
 $scope.voyageInfo = null;
 
 $scope.service = {
		    proformadetails: [],
		    distanceIn: 0,
		    speed: 0,
		    portstay: 0,
		    seadays: 0
		};
 
 $scope.onVesselSelect = function($item) {

	    
	    $scope.vesselSummary.vesselCode = $item.id; 
	    $scope.vesselSummary.vesselName = $item.text;

	    $http.post('app/commonUtility/voyageList?vesselCode=' + $item.id)
	        .success(function(datas) {
	            $scope.voyageList = datas;
	            $scope.vesselSummary.voyageNo = ''; 
	        });
	};


			$scope.vesselVoyageDetails = [];

                
                $scope.getVoyageTotal = function (field) {
                    var total = 0;
                    if (!$scope.vesselVoyageDetails || !$scope.vesselVoyageDetails.length) {
                        return 0;
                    }
                    angular.forEach($scope.vesselVoyageDetails, function (row) {
                        var value = parseFloat(row[field]);
                        if (!isNaN(value)) {
                            total += value;
                        }
                    });
                    return total;
                };
                
                //average
                
                $scope.getVoyageAverage = function (field) {
                    var total = 0;
                    if (!$scope.vesselVoyageDetails || !$scope.vesselVoyageDetails.length) {
                        return 0;
                    }
                    
                    for (var i = 1; i < $scope.vesselVoyageDetails.length; i++) {
                        var row = $scope.vesselVoyageDetails[i];
                        var value = parseFloat(row[field]);
                        if (!isNaN(value)) {
                            total += value;
                        }
                    }

                    var count = $scope.vesselVoyageDetails.length - 1;
                    var average = total / count;
                    
                    return average;
                };

                
                // Function to calculate VLSFO consumption
                $scope.getVlsoCons = function() {
                    const vlsoSea = parseFloat($scope.vesselSummary.vlsoSea) || 0;
                    const vlsoPort = parseFloat($scope.vesselSummary.vlsoPort) || 0;
                    const TotSeaDay = $scope.getVoyageTotal('seadays') || 0;
                    const TotPortDay = $scope.getVoyageTotal('portdays') || 0;

                    return (vlsoSea * TotSeaDay) + (vlsoPort * TotPortDay);
                };

                // Function to calculate MGO consumption
                $scope.getMgoCons = function() {
                    const mgoPort = parseFloat($scope.vesselSummary.mgoPort) || 0;
                    const TotPortDay = $scope.getVoyageTotal('portdays') || 0;

                    return mgoPort * TotPortDay;
                };

                $scope.getBunkerCost = function() {
                    const VlsoCons = $scope.getVlsoCons() || 0;
                    const MgoCons = $scope.getMgoCons() || 0;
                    const VlsoPrice = parseFloat($scope.vesselSummary.vlsoPrice) || 0;
                    const MgoPrice = parseFloat($scope.vesselSummary.mgoPrice) || 0;

                    return (VlsoCons * VlsoPrice) + (MgoCons * MgoPrice);
                };

                
                /* Total cost = port charge + bunker + EWRI + misc + others + hire.
                   EWRI (02-Nov-2026) and Misc (12-Nov-2026) have their own lines. */
                $scope.getTotalExpense = function() {
                    const portCharge = $scope.getVoyageTotal('portCharge') || 0;
                    const bunkerCost = $scope.getBunkerCost() || 0;
                    const ewri = parseFloat($scope.vesselSummary.ewri) || 0;
                    const misc = parseFloat($scope.vesselSummary.misc) || 0;
                    const otherCharge = parseFloat($scope.vesselSummary.otherCharge) || 0;
                    const ttlHire = $scope.getTtlHire() || 0;

                    return portCharge + bunkerCost + ewri + misc + otherCharge + ttlHire;
                };

                $scope.getDailyCost = function() {
                    const rvdays = parseFloat($scope.vesselSummary.rvdays) || 0;  // D6
                    const ttlHire = (rvdays * (parseFloat($scope.vesselSummary.charter_hire) || 0)) || 0; // D28

                    if (rvdays === 0) return 0; // avoid division by zero
                    return ttlHire / rvdays;
                };

                
                /* Slot cost / TEU = total cost / effective TEU (round off cost is no longer used). */
                $scope.getSlotCost = function() {
                    const effTeu = parseFloat($scope.vesselSummary.eff_teu) || 0;

                    if (effTeu === 0) return 0; // avoid divide-by-zero
                    return ($scope.getTotalExpense() || 0) / effTeu;
                };

                /* R/V slot cost for a target G.P = (total cost + G.P) / effective TEU. */
                $scope.getRvSlotCost = function(gp) {
                    const effTeu = parseFloat($scope.vesselSummary.eff_teu) || 0;

                    if (effTeu === 0) return 0;
                    return (($scope.getTotalExpense() || 0) + (parseFloat(gp) || 0)) / effTeu;
                };

                /* ==========================================================
                 * ACTUALS - every figure below mirrors the proforma formula
                 * above, driven by the actual columns of the port grid and
                 * the actual bunker / cost inputs.
                 * ========================================================== */

                /*
                 * Where the voyage has been costed the real figure wins; otherwise fall back
                 * to the same formula the proforma uses, driven by whatever has been keyed.
                 */
                $scope.getVlsoConsAct = function() {
                    if ($scope.actualsInfo.bunkerLoaded) {
                        return parseFloat($scope.vesselSummary.actVlsoCons) || 0;
                    }
                    const vlsoSea = parseFloat($scope.vesselSummary.actVlsoSea) || 0;
                    const vlsoPort = parseFloat($scope.vesselSummary.actVlsoPort) || 0;

                    return (vlsoSea * ($scope.getVoyageTotal('actSeadays') || 0))
                         + (vlsoPort * ($scope.getVoyageTotal('actPortdays') || 0));
                };

                $scope.getMgoConsAct = function() {
                    if ($scope.actualsInfo.bunkerLoaded) {
                        return parseFloat($scope.vesselSummary.actMgoCons) || 0;
                    }
                    const mgoPort = parseFloat($scope.vesselSummary.actMgoPort) || 0;

                    return mgoPort * ($scope.getVoyageTotal('actPortdays') || 0);
                };

                /*
                 * ACTUAL COSTS = what is posted in the ledger for the voyage (27-Oct-2026). Nothing
                 * is taken from Voyage Costing and nothing is keyed: a line stays 0 until the ledger
                 * has an entry for it. The heads are grouped as in the Voyage Profitability Report,
                 * so Total cost - Actuals equals its expense.
                 */
                $scope.ledgerActual = function(key) {
                    return parseFloat(($scope.ledgerActuals || {})[key]) || 0;
                };

                /* fuel oil consumption heads (5002) */
                $scope.getBunkerCostAct = function() {
                    return $scope.ledgerActual('bunker');
                };

                /* port expenses (5008) + agency fees (5001) + container commission (5012) */
                $scope.getPortChargeAct = function() {
                    return $scope.ledgerActual('portExpense') + $scope.ledgerActual('agency') + $scope.ledgerActual('commission');
                };

                $scope.getTtlHire = function() {
                    return (parseFloat($scope.vesselSummary.rvdays) || 0) * (parseFloat($scope.vesselSummary.charter_hire) || 0);
                };

                /* charter hire heads (5000) */
                $scope.getTtlHireAct = function() {
                    return $scope.ledgerActual('hire');
                };

                /*
                 * Same formula as getTotalExpense(): port + bunker + EWRI + misc + others + hire.
                 * Always adds up the actual rows above it, never the Voyage Costing total.
                 */
                $scope.getTotalExpenseAct = function() {
                    return ($scope.getPortChargeAct() || 0)
                         + ($scope.getBunkerCostAct() || 0)
                         + ($scope.getEwriAct() || 0)
                         + ($scope.getMiscAct() || 0)
                         + ($scope.getOtherChargeAct() || 0)
                         + ($scope.getTtlHireAct() || 0);
                };

                /* 50110004 WAR RISK EXPENSES */
                $scope.getEwriAct = function() {
                    return $scope.ledgerActual('ewri');
                };

                /* the four misc heads (50080002, 50080004, 50090010, 50110003) - ledger only */
                $scope.getMiscAct = function() {
                    return $scope.ledgerActual('misc');
                };

                /* every other expense head of the voyage (5011 survey, 5009 ...) */
                $scope.getOtherChargeAct = function() {
                    return $scope.ledgerActual('other');
                };

                $scope.getSlotCostAct = function() {
                    const effTeu = parseFloat($scope.vesselSummary.eff_teu) || 0;

                    if (effTeu === 0) return 0;
                    return ($scope.getTotalExpenseAct() || 0) / effTeu;
                };

                /* --- revenue: the matrix actuals are already net of credit notes --- */
                $scope.getCreditNoteAct = function() {
                    return parseFloat($scope.actualsInfo.creditNote) || 0;
                };

                $scope.getRevenueGrossAct = function() {
                    return ($scope.getTotalActual('revenue') || 0) + $scope.getCreditNoteAct();
                };

                /* --- P&L summary: net revenue less total cost --- */
                $scope.getPlForecast = function() {
                    return ($scope.getTotal('revenue') || 0) - ($scope.getTotalExpense() || 0);
                };

                $scope.getPlActual = function() {
                    return ($scope.getTotalActual('revenue') || 0) - ($scope.getTotalExpenseAct() || 0);
                };

                /* --- Summary chart: forecast vs actual bars, widths relative to the biggest figure in the group --- */
                $scope.chartGroups = [
                    { title: 'Revenue, cost and P&L', items: [
                        { label: 'Revenue', f: 'getTotal', fArg: 'revenue', a: 'getTotalActual', aArg: 'revenue' },
                        { label: 'Total cost', f: 'getTotalExpense', a: 'getTotalExpenseAct' },
                        { label: 'P&L', f: 'getPlForecast', a: 'getPlActual' }
                    ]},
                    { title: 'Cost heads', items: [
                        { label: 'Port', f: 'getVoyageTotal', fArg: 'portCharge', a: 'getPortChargeAct' },
                        { label: 'Bunker', f: 'getBunkerCost', a: 'getBunkerCostAct' },
                        { label: 'EWRI', f: 'ewri', a: 'getEwriAct' },
                        { label: 'Misc', f: 'misc', a: 'getMiscAct' },
                        { label: 'Others', f: 'otherCharge', a: 'getOtherChargeAct' },
                        { label: 'Hire', f: 'getTtlHire', a: 'getTtlHireAct' }
                    ]}
                ];

                $scope.chartValue = function(item, side) {
                    var key = side === 'f' ? item.f : item.a;
                    var arg = side === 'f' ? item.fArg : item.aArg;
                    if (typeof $scope[key] === 'function') {
                        return parseFloat($scope[key](arg)) || 0;
                    }
                    return parseFloat($scope.vesselSummary[key]) || 0;   // keyed figures
                };

                /* % of the bar track - negative values (a loss) draw from zero with no length */
                $scope.chartWidth = function(group, item, side) {
                    var max = 0;
                    angular.forEach(group.items, function(i) {
                        max = Math.max(max, Math.abs($scope.chartValue(i, 'f')), Math.abs($scope.chartValue(i, 'a')));
                    });
                    var value = $scope.chartValue(item, side);
                    if (max <= 0 || value <= 0) return 0;
                    return Math.round((value / max) * 100);
                };

                /* --- variance ---
                 * Both are signed favourable-positive, so green always means good:
                 * a cost saved is proforma - actual, revenue earned is actual - proforma.
                 */
                $scope.varCost = function(proforma, actual) {
                    return (parseFloat(proforma) || 0) - (parseFloat(actual) || 0);
                };

                $scope.varRevenue = function(proforma, actual) {
                    return (parseFloat(actual) || 0) - (parseFloat(proforma) || 0);
                };

                /* P&L amounts: profit green, loss red */
                $scope.plClass = function(value) {
                    var v = parseFloat(value) || 0;
                    return v > 0 ? 'vp-pos' : (v < 0 ? 'vp-neg' : '');
                };

                $scope.varClass = function(value) {
                    var v = parseFloat(value) || 0;
                    if (v > 0) return 'vp-pos';
                    if (v < 0) return 'vp-neg';
                    return '';
                };

               

    $scope.vesselList = [];
    $scope.vesselCode = '';

    $scope.vesselHeader = {
        vesselName : '',
        vesselCode : '',
        serviceCode : '',
        remarks : ''
    };
    
     $scope.voyageestimation = {
        vesselName : '',
        vesselCode : '',
        serviceCode : '',
     
    };

    $scope.vesselObj = new Object();
    $scope.serviceObj = new Object();
    $scope.mergeCells = [];
    $scope.voyageMergeCells = [];
    $scope.vesselMergeCells = [];
    $scope.addRowIndex = [];
    $scope.addNewRowIndex = '';
    $scope.actualVoyageLength = 0;
    $scope.employeeList = [];
    $scope.terminalList = [];
    $scope.userCompany='';
    var handsonCol = [];
    var isRender = true;
    $scope.approveFlag=false;
    var isExported = false;
    var renderIndex = 0;
    $scope.actionFlag='';
    var checkboxIndex=1;
    $scope.legList = ['WB','EB', 'NB','SB'];
    

    $scope.generateSectorLegs = function(pocString) {
        // Only generate default legs if we aren't in Edit mode and list is empty
        if ($scope.isEdit || ($scope.sectorLegs && $scope.sectorLegs.length > 0)) {
            return;
        }
        
        var ports = pocString.split('-').map(p => p.trim());
        if (ports.length >= 2) {
            $scope.sectorLegs = [{
                direction: 'WB',
                polIndex: 0,
                podIndex: ports.length - 1,
                calculatedPercent: '100%',
                percentValue: 1
            }];
        }
    };


    // 3. Unified POC Watcher - ACTS AS SCREEN GENERATOR
    $scope.$watch('vesselSummary.poc', function(newValue) {
        if (!newValue || newValue.trim() === "") {
            return; 
        }
        var portNames = newValue.split('-').map(p => p.trim()).filter(p => p.length > 0);

        // Sync Main Voyage Details Table
        var updatedDetails = portNames.map(function(name, index) {
            if ($scope.vesselVoyageDetails && $scope.vesselVoyageDetails[index]) {
                $scope.vesselVoyageDetails[index].portName = name;
                return $scope.vesselVoyageDetails[index];
            } else {
                return {
                    portName: name, distance: 0, eca: 0, weather: 0,
                    speed: 14, seadays: 0, portdays: 0, portCharge: 0,
                    arrival: '', departure: '',
                    // seeded so the Actual line shows 0 rather than an empty box
                    actDistance: 0, actEca: 0, actWeather: 0, actSpeed: 0,
                    actSeadays: 0, actPortdays: 0, actPortCharge: 0,
                    actArrival: '', actDeparture: ''
                };
            }
        });

        $scope.vesselVoyageDetails = updatedDetails;
        
        // Refresh calculations and Ship P&L Tab
        $timeout(function() {
            $scope.generateSectorLegs(newValue);
            $scope.prepareDynamicLayout(); 
        });
    }, true);


        $scope.removeRow = function(index) {
            $scope.rows.splice(index, 1);

        };
       $scope.cancel = function() {
             $location.path("/operations/voyage/VoyageEstimationlist");
          };
  
    
  
    $scope.getDropdownvalue = function() {

        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
           
        }).error(function(data) {
        });
        
          $http.get('bunkerRequest/getport').success(function(datas) {           
             $scope.portList = datas.portofSupplyList;
            }).error(function(datas) {
         });
         
           $http.get("app/billofladding/shipperList").success(function(response) {
            $scope.shipperList = response.shipperList;
            $scope.consigneeList = response.shipperList;
            $scope.notifyList = response.shipperList;
        });

    };
    $scope.getDropdownvalue();
    

    
    // Sectorial Percentage & Slot cost

    $scope.$watch('vesselVoyageDetails', function (newVal, oldVal) {

        if (!newVal || !$scope.sectorLegs || !$scope.sectorLegs.length) return;

        // Recalculate every sector leg
        angular.forEach($scope.sectorLegs, function (leg) {
            $scope.validateAndCalculateLeg(leg);
        });

    }, true);
    
    
    $scope.$watch('vesselSummary.eff_teu', function() {
        var teu = parseFloat($scope.vesselSummary.eff_teu) || 0;
        $scope.vesselSummary.eff_teu_weight = Number((teu * 14).toFixed(2));
        // cell % is a share of the vessel, so a new capacity re-reads them all
        angular.forEach($scope.dynamicRows || [], function(row) { $scope.refreshCellPercents(row); });
    });

    /*
     * The R/V slot cost of each G.P level and the leg rates below are worked out on the fly
     * from the total cost (getRvSlotCost / getLegRate), so they follow every cost on screen
     * without watchers. Only the leg's share of the distance is kept on the leg.
     */

 // 1. Function to add a new manual leg column
    $scope.addSectorColumn = function() {
        var newLeg = {
            direction: 'WB',
            polIndex: null,
            podIndex: null,
            calculatedPercent: '0.00%',
            percentValue: 0
        };
        $scope.sectorLegs.push(newLeg);
    };

    /* Min slot rate of a leg: its distance share x the R/V slot cost (break-even when gp is null). */
    $scope.getLegRate = function(leg, gp) {
        var share = parseFloat(leg.percentValue) || 0;
        var slot = (gp === null || gp === undefined) ? $scope.getSlotCost() : $scope.getRvSlotCost(gp);
        return (parseFloat(slot) || 0) * share;
    };

    // 2. Function to remove the last leg column
    $scope.removeSectorColumn = function() {
        if ($scope.sectorLegs.length > 0) {
            $scope.sectorLegs.splice($scope.sectorLegs.length - 1, 1);
        }
    };

    // 3. Validation and Formula Calculation
    $scope.validateAndCalculateLeg = function (legObj) {

        if (legObj.polIndex == null || legObj.podIndex == null) {
            legObj.calculatedPercent = '0.00%';
            legObj.percentValue = 0;
            return;
        }

        var startIndex = parseInt(legObj.polIndex);
        var endIndex = parseInt(legObj.podIndex);

        if (endIndex <= startIndex) {
            legObj.calculatedPercent = '0.00%';
            legObj.percentValue = 0;
            return;
        }

        // 1️⃣ Calculate total distance
        var totalDist = 0;
        angular.forEach($scope.vesselVoyageDetails, function (r) {
            totalDist += parseFloat(r.distance || 0);
        });

        if (totalDist === 0) return;

        // 2️⃣ Calculate sub distance
        var subDistance = 0;
        for (var i = startIndex + 1; i <= endIndex; i++) {
            subDistance += parseFloat($scope.vesselVoyageDetails[i].distance || 0);
        }

        var numericPercent = subDistance / totalDist;
        legObj.calculatedPercent = (numericPercent * 100).toFixed(2) + '%';
        // the rates themselves come from getLegRate(), always against the current total cost
        legObj.percentValue = numericPercent;
    };

// Dynamic Screen Creation

    
    /* A matrix cell: the forecast the user keys, plus the sailed figures read back from the voyage. */
    $scope.newMatrixCell = function() {
        return { teuPercent: 0, tonPercent: 0, teus: 0, ton: 0, rate: 0, revenue: 0,
                 actTeus: 0, actTon: 0, actRate: 0, actRevenue: 0 };
    };

    /*
     * Estimates saved before the actual bands existed hold cells with only the forecast
     * keys, and a cell is missing altogether if the rotation changed since the save.
     * Fill the gaps with 0 so the grid never shows an empty box.
     */
    $scope.normalizeCells = function(row) {
        row.cells = row.cells || {};

        angular.forEach($scope.portCodes, function(col) {
            if (!row.cells[col]) {
                row.cells[col] = $scope.newMatrixCell();
                return;
            }
            angular.forEach($scope.newMatrixCell(), function(defaultValue, key) {
                var current = row.cells[col][key];
                if (current === undefined || current === null || current === '') {
                    row.cells[col][key] = defaultValue;
                }
            });
        });
    };

    $scope.prepareDynamicLayout = function() {
        if (!$scope.vesselSummary.poc || !$scope.vesselVoyageDetails) return;

        var rawCodes = $scope.vesselSummary.poc.split('-').map(p => p.trim());
        var codes = rawCodes.filter((item, pos) => rawCodes.indexOf(item) === pos);

        // The voyage often lifts cargo between ports the rotation never listed. Once the
        // actuals bring some in, OTHERS becomes a real row / column so nothing is dropped.
        if ($scope.hasUnplanned && codes.indexOf($scope.UNPLANNED_KEY) === -1) {
            codes.push($scope.UNPLANNED_KEY);
        }
        $scope.portCodes = codes;

        /*
         * This runs again whenever the POC, the port list or the voyage number changes, so
         * it must never throw away what the user has keyed. Anything already entered for a
         * port that is still in the rotation is carried over; only genuinely new ports start
         * at zero. Rebuilding blind used to blank the whole forecast and leave the actual
         * band as the only figures on screen.
         */
        var existingRows = {};
        angular.forEach($scope.dynamicRows || [], function(row) {
            existingRows[row.code] = row;
        });

        $scope.dynamicRows = $scope.portCodes.map(code => {
            let previous = existingRows[code];
            let portData = $scope.vesselVoyageDetails.find(d => d.portName === code)
                        || (previous && previous.data) || {};
            let cells = {};

//            portData.opsTeu = portData.opsTeu || 0;
//            portData.opsTon = portData.opsTon || 0;

            $scope.portCodes.forEach(col => {
                cells[col] = (previous && previous.cells && previous.cells[col])
                           ? previous.cells[col]
                           : $scope.newMatrixCell();
            });

            portData.totalTeus = 0;
            portData.totalTon = 0;
            portData.totalRevenue = 0;

            let row = { code: code, data: portData, cells: cells,
                        remarks: previous ? previous.remarks : '',
                        tradeRemarks: previous ? previous.tradeRemarks : '' };

            $scope.normalizeCells(row);
            $scope.calculateManual(row);   // restore the row totals from the carried cells
            return row;
        });
    };

    $scope.calculateFromPercent = function(row, colKey, type) {
        let cell = row.cells[colKey];
        let effTeu = Number($scope.vesselSummary.eff_teu) || 0;
        let effTon = Number($scope.vesselSummary.eff_teu_weight) || 0;

     // ---- Validate total percent should not exceed 100 ----
        let totalPct = 0;

        angular.forEach(row.cells, function(c, key) {
            if (row.code === key) return; // skip POL=POD
            totalPct += Number(type === 'teu' ? c.teuPercent : c.tonPercent) || 0;
        });

        if (totalPct > 100) {
        	logger.logError("Percentage cannot exceed 100%");
            if (type === 'teu') {
                cell.teuPercent = 0;
                cell.teus = 0;
            } else {
                cell.tonPercent = 0;
                cell.ton = 0;
            }
            return;
        }
        
        

        // a cell's % is its share of the whole vessel, at every port (28-Oct-2026): the old
        // "discharged + remaining space" base is gone. Vessel fill per port is getPortFill.
        if (type === 'teu') {
            cell.teus = Math.round(effTeu * (Number(cell.teuPercent) || 0) / 100);
        } else {
            cell.ton = Math.round(effTon * (Number(cell.tonPercent) || 0) / 100);
        }

        $scope.calculateManual(row, type === 'teu' ? 'teus' : 'ton', colKey, true);
    };

    /* share of the vessel, in %: TEU against Effective TEU, TON against its tonnage at 14 MT */
    function shareOf(value, capacity) {
        return capacity > 0 ? Number(((Number(value) || 0) * 100 / capacity).toFixed(2)) : 0;
    }

    /* fill every cell's % from its TEU / TON - on load, and when Effective TEU changes */
    $scope.refreshCellPercents = function(row) {
        let effTeu = Number($scope.vesselSummary.eff_teu) || 0;
        let effTon = Number($scope.vesselSummary.eff_teu_weight) || 0;
        angular.forEach(row.cells, function(cell, key) {
            if (row.code === key) return;
            cell.teuPercent = shareOf(cell.teus, effTeu);
            cell.tonPercent = shareOf(cell.ton, effTon);
        });
    };

    /*
     * On board when the vessel sails from this port = loaded here + ROB. ROB is what earlier
     * ports loaded for a POD after this one; a POD earlier in the rotation than its POL is
     * discharged on the next round, so it stays on board to the end. OTHERS has no known
     * POD and counts only at its loading port. The first port has no ROB.
     */
    $scope.getOnBoard = function(row, type) {
        var field = type === 'ton' ? 'ton' : 'teus';
        var codes = $scope.portCodes || [];
        var n = codes.indexOf(row.code);
        var total = 0;
        ($scope.dynamicRows || []).forEach(function(r, i) {
            if (i > n) return;
            angular.forEach(r.cells, function(cell, col) {
                if (col === r.code) return;
                var v = Number(cell[field]) || 0;
                if (i === n) { total += v; return; }          // loaded here
                var j = codes.indexOf(col);
                if (col === $scope.UNPLANNED_KEY || j < 0) return;
                if (j > n || j < i) total += v;               // still on board (ROB)
            });
        });
        return total;
    };

    /* vessel fill on sailing = (loaded here + ROB) / capacity */
    $scope.getPortFill = function(row, type) {
        var cap = Number(type === 'ton' ? $scope.vesselSummary.eff_teu_weight : $scope.vesselSummary.eff_teu) || 0;
        return cap > 0 ? $scope.getOnBoard(row, type) * 100 / cap : 0;
    };

    $scope.calculateManual = function(row, fieldType, colKey, fromPercent) {
        let totalTeus = 0; let totalTon = 0; let totalRevenue = 0;

        // Logic for the specific cell being edited
        if (colKey) {
            let cell = row.cells[colKey];
            let teus = Number(cell.teus) || 0;
            let rate = Number(cell.rate) || 0;
            let revenue = Number(cell.revenue) || 0;
            let effTeu = Number($scope.vesselSummary.eff_teu) || 0;
            let effTon = Number($scope.vesselSummary.eff_teu_weight) || 0;

            // a TEU entry fills the tons at 14 MT per TEU (same factor as Effective TEU);
            // the user can overwrite the tons afterwards. The % follows the figure, except
            // the one the user is typing into.
            if (fieldType === 'teus') {
                cell.ton = Math.round(teus * 14);
                cell.tonPercent = shareOf(cell.ton, effTon);
                if (!fromPercent) cell.teuPercent = shareOf(teus, effTeu);
            } else if (fieldType === 'ton' && !fromPercent) {
                cell.tonPercent = shareOf(cell.ton, effTon);
            }

            if (fieldType === 'teus' || fieldType === 'rate') {
                // If user changes TEUs or Rate, calculate new Revenue
                cell.revenue = Math.round(teus * rate);
            } else if (fieldType === 'revenue') {
                // If user changes Revenue, calculate new Rate (Weighted)
                cell.rate = teus > 0 ? (revenue / teus).toFixed(2) : 0;
            }
        } else {
            $scope.refreshCellPercents(row);   // loading a row: % from the saved figures
        }

        // Recalculate Row Totals
        angular.forEach(row.cells, function(cell, key) {
            if (row.code === key) return; 
            totalTeus += Number(cell.teus) || 0;
            totalTon += Number(cell.ton) || 0;
            totalRevenue += Number(cell.revenue) || 0;
        });

        row.data.totalTeus = totalTeus;
        row.data.totalTon = totalTon;
        row.data.totalRevenue = totalRevenue;
    };

    // --- Column aggregation functions ---

    $scope.getFinalColumnTeus = function(col) {
        let total = 0;
        angular.forEach($scope.dynamicRows, row => { total += Number(row.cells[col].teus) || 0; });
        return total;
    };

    $scope.getFinalColumnTon = function(col) {
        let total = 0;
        angular.forEach($scope.dynamicRows, row => { total += Number(row.cells[col].ton) || 0; });
        return total;
    };

    $scope.getFinalColumnRevenue = function(col) {
        let total = 0;
        angular.forEach($scope.dynamicRows, row => { total += Number(row.cells[col].revenue) || 0; });
        return total;
    };

    $scope.getFinalColumnRate = function(col) {
        let rev = $scope.getFinalColumnRevenue(col);
        let teus = $scope.getFinalColumnTeus(col);
        return teus > 0 ? (rev / teus) : 0; // Weighted Average Rate
    };

    $scope.getTotal = function(type) {
        let grandTotal = 0;
        angular.forEach($scope.dynamicRows, row => {
            if (type === 'teus') grandTotal += row.data.totalTeus || 0;
            else if (type === 'ton') grandTotal += row.data.totalTon || 0;
            else if (type === 'revenue') grandTotal += row.data.totalRevenue || 0;
        });
        return grandTotal;
    };

    // --- Actual aggregation - same shape as the forecast functions above ---

    var ACT_FIELD = { teus: 'actTeus', ton: 'actTon', revenue: 'actRevenue' };

    $scope.getRowActual = function(row, type) {
        let total = 0;
        angular.forEach(row.cells, function(cell, key) {
            if (row.code === key) return;   // diagonal is never loaded
            total += Number(cell[ACT_FIELD[type]]) || 0;
        });
        return total;
    };

    $scope.getRowActualRate = function(row) {
        let teus = $scope.getRowActual(row, 'teus');
        return teus > 0 ? ($scope.getRowActual(row, 'revenue') / teus) : 0;
    };

    $scope.getFinalColumnActual = function(col, type) {
        let total = 0;
        angular.forEach($scope.dynamicRows, row => {
            if (row.cells[col]) total += Number(row.cells[col][ACT_FIELD[type]]) || 0;
        });
        return total;
    };

    $scope.getFinalColumnActualRate = function(col) {
        let teus = $scope.getFinalColumnActual(col, 'teus');
        return teus > 0 ? ($scope.getFinalColumnActual(col, 'revenue') / teus) : 0;
    };

    $scope.getTotalActual = function(type) {
        let grandTotal = 0;
        angular.forEach($scope.dynamicRows, row => { grandTotal += $scope.getRowActual(row, type); });
        return grandTotal;
    };

    /*
     * Loading and revenue are favourable when the actual beats the forecast,
     * so the variance is actual - forecast right across the matrix.
     */
    $scope.varCell = function(cell, type) {
        if (!cell) return 0;
        var forecast = { teus: 'teus', ton: 'ton', revenue: 'revenue', rate: 'rate' }[type];
        var actual = { teus: 'actTeus', ton: 'actTon', revenue: 'actRevenue', rate: 'actRate' }[type];
        return (Number(cell[actual]) || 0) - (Number(cell[forecast]) || 0);
    };

    /*
     * Pulls the sailed figures for the vessel / voyage on screen: TEUS and TON from
     * loading_summary, revenue from the BL-wise single invoice, and the real berthing /
     * sailing times of each port call. Nothing here is ever keyed by the user.
     */
    $scope.loadActuals = function() {
        var vesselCode = $scope.vesselSummary.vesselCode;
        var voyageNo = $scope.vesselSummary.voyageNo;

        if (!vesselCode || !voyageNo || !$scope.dynamicRows || !$scope.dynamicRows.length) {
            return;
        }

        $http.get('voyage/voyageEstimation/actuals', {
            params: { vesselCode: vesselCode, voyageNo: voyageNo, poc: $scope.vesselSummary.poc }
        }).success(function(data) {
            $scope.applyActuals(data);
        }).error(function() {
            logger.logError("Could not load the sailed figures for this voyage.");
        });
    };

    $scope.applyActuals = function(data) {
        if (!data) return;

        var rows = data.actualLoading || [];

        // OTHERS only exists when the voyage actually carried something outside the rotation
        var unplanned = rows.some(function(a) {
            return a.polKey === $scope.UNPLANNED_KEY || a.podKey === $scope.UNPLANNED_KEY;
        });
        if (unplanned && !$scope.hasUnplanned) {
            $scope.hasUnplanned = true;
            $scope.addUnplannedBucket();
        } else if (!unplanned && $scope.hasUnplanned) {
            // switched to a voyage that stayed on its rotation
            $scope.hasUnplanned = false;
            $scope.removeUnplannedBucket();
        }

        // clear before applying, so a re-read never doubles up
        angular.forEach($scope.dynamicRows, function(row) {
            angular.forEach(row.cells, function(cell) {
                cell.actTeus = 0; cell.actTon = 0; cell.actRevenue = 0; cell.actRate = 0;
            });
        });

        var blCount = 0, uninvoiced = 0, unplannedTeus = 0, creditNote = 0;

        // credit notes are already taken off each pair's revenue - keep the total for the Summary
        angular.forEach(rows, function(actual) {
            creditNote += Number(actual.creditNote) || 0;
        });

        angular.forEach(rows, function(actual) {
            var row = $scope.dynamicRows.find(function(r) { return r.code === actual.polKey; });
            if (!row) return;
            if (!row.cells[actual.podKey]) row.cells[actual.podKey] = $scope.newMatrixCell();

            var cell = row.cells[actual.podKey];
            cell.actTeus += Number(actual.teus) || 0;
            cell.actTon += Number(actual.tons) || 0;
            cell.actRevenue += Number(actual.revenue) || 0;
            cell.actRate = cell.actTeus > 0 ? Math.round(cell.actRevenue / cell.actTeus) : 0;

            blCount += Number(actual.blCount) || 0;
            uninvoiced += Number(actual.uninvoicedCount) || 0;
            if (actual.polKey === $scope.UNPLANNED_KEY || actual.podKey === $scope.UNPLANNED_KEY) {
                unplannedTeus += Number(actual.teus) || 0;
            }
        });

        $scope.applyActualPortTimes(data.actualPortTimes);
        $scope.applyActualCosting(data.actualCosting);

        $scope.actualsInfo.blCount = blCount;
        $scope.actualsInfo.uninvoiced = uninvoiced;
        $scope.actualsInfo.unplannedTeus = unplannedTeus;
        $scope.actualsInfo.creditNote = creditNote;
        $scope.actualsInfo.loaded = rows.length > 0;

        $scope.voyageInfo = data.voyageInfo || null;
    };

    /*
     * Cost actuals saved against the voyage: voyage_costing_summary for the money and
     * bunker_consumption for what was actually burnt. Anything that arrives here is shown
     * read-only - it belongs to Voyage Costing, not to this screen. What never arrives
     * (per-port charge, distance, ECA, weather, speed, round off) stays open for entry.
     */
    $scope.applyActualCosting = function(costing) {
        $scope.actualsInfo = $scope.actualsInfo || {};
        $scope.actualsInfo.costingLoaded = false;
        $scope.actualsInfo.bunkerLoaded = false;
        $scope.actualsInfo.portCostLoaded = false;
        $scope.actualsInfo.ledgerLoaded = false;
        $scope.ledgerActuals = {};

        if (!costing) return;

        // actual costs: the ledger only - every line is 0 until something is posted for it
        $scope.ledgerActuals = {
            portExpense: costing.ledgerPortExpense, agency: costing.ledgerAgency, commission: costing.ledgerCommission,
            bunker: costing.ledgerBunker, hire: costing.ledgerHire, ewri: costing.ledgerEwri,
            misc: costing.ledgerMisc, other: costing.ledgerOther
        };
        $scope.actualsInfo.ledgerLoaded = costing.ledgerRows > 0;
        $scope.vesselSummary.actEwri = costing.ledgerEwri || 0;           // saved / exported as shown
        $scope.vesselSummary.actMisc = costing.ledgerMisc || 0;
        $scope.vesselSummary.actOtherCharge = costing.ledgerOther || 0;

        // actual port charge: Costing page Port + Agency Cost, container commission from the ledger
        $scope.vesselSummary.actContainerCommission = costing.containerCommission || 0;
        if (costing.portCostRows > 0) {
            $scope.actualsInfo.portCostLoaded = true;
            $scope.vesselSummary.actPortCost = costing.portCost;
            $scope.vesselSummary.actAgencyCost = costing.agencyCost;
        }

        // R/V days come back even for a running voyage, worked out from the port reports
        if (costing.rvDays > 0) {
            $scope.vesselSummary.actRvdays = costing.rvDays;
            $scope.actualsInfo.rvDaysLoaded = true;
        }

        if (costing.costingRows > 0) {
            $scope.actualsInfo.costingLoaded = true;

            $scope.vesselSummary.actBunkerCost = costing.bunkerCost;
            $scope.vesselSummary.actTtlHire = costing.charterHire;
            $scope.vesselSummary.actTotalCost = costing.totalOperatingCost;
        }

        // EWRI, Misc and Others actuals are the ledger figures set above

        if (costing.bunkerRows > 0) {
            $scope.actualsInfo.bunkerLoaded = true;

            $scope.vesselSummary.actVlsoCons = costing.vlsfoQty;
            $scope.vesselSummary.actMgoCons = costing.mgoQty;
            $scope.vesselSummary.actVlsoPrice = costing.vlsfoRate;
            $scope.vesselSummary.actMgoPrice = costing.mgoRate;
        }
    };

    /* Adds the OTHERS row and column, keeping the rotation columns in sailing order. */
    $scope.addUnplannedBucket = function() {
        if ($scope.portCodes.indexOf($scope.UNPLANNED_KEY) === -1) {
            $scope.portCodes.push($scope.UNPLANNED_KEY);
        }
        angular.forEach($scope.dynamicRows, function(row) {
            if (!row.cells[$scope.UNPLANNED_KEY]) {
                row.cells[$scope.UNPLANNED_KEY] = $scope.newMatrixCell();
            }
        });
        if (!$scope.dynamicRows.find(function(r) { return r.code === $scope.UNPLANNED_KEY; })) {
            var cells = {};
            $scope.portCodes.forEach(function(col) { cells[col] = $scope.newMatrixCell(); });
            $scope.dynamicRows.push({
                code: $scope.UNPLANNED_KEY,
                data: { totalTeus: 0, totalTon: 0, totalRevenue: 0 },
                cells: cells,
                remarks: '',
                tradeRemarks: ''
            });
        }
    };

    /* Drops OTHERS again, unless the user has keyed a forecast against it. */
    $scope.removeUnplannedBucket = function() {
        var bucket = $scope.dynamicRows.find(function(r) { return r.code === $scope.UNPLANNED_KEY; });
        if (bucket && (Number(bucket.data.totalTeus) || 0) > 0) {
            $scope.hasUnplanned = true;   // keyed by hand, leave it alone
            return;
        }

        $scope.portCodes = $scope.portCodes.filter(function(c) { return c !== $scope.UNPLANNED_KEY; });
        $scope.dynamicRows = $scope.dynamicRows.filter(function(r) { return r.code !== $scope.UNPLANNED_KEY; });
        angular.forEach($scope.dynamicRows, function(row) { delete row.cells[$scope.UNPLANNED_KEY]; });
    };

    /*
     * Actual arrival = when the vessel berthed, actual departure = when she sailed.
     * Matched on port code and, where a port is called twice, on the order of the calls.
     */
    $scope.applyActualPortTimes = function(portTimes) {
        $scope.actualsInfo.portTimesLoaded = !!(portTimes && portTimes.length);

        // the rotation actually called, in report order - shown against the proforma POC
        $scope.vesselSummary.actPoc = (portTimes || []).map(function(t) {
            return (t.portCode || '').trim();
        }).filter(function(code) { return code.length > 0; }).join(' - ');

        if (!portTimes || !portTimes.length || !$scope.vesselVoyageDetails) return;

        // the closing call comes from the next voyage's first arrival - it only ever fills the last row
        var calls = portTimes.filter(function(t) { return !t.endCall; });
        var endCall = portTimes.find(function(t) { return t.endCall; });

        var used = {};
        var filled = [];
        angular.forEach($scope.vesselVoyageDetails, function(gridRow, index) {
            var code = (gridRow.portName || '').trim();
            var seen = used[code] || 0;
            gridRow.actEndCallPort = '';

            var matches = calls.filter(function(t) {
                return (t.portCode || '').trim() === code || (t.portIso || '').trim() === code;
            });

            if (matches.length > seen) {
                gridRow.actArrival = matches[seen].arrival || gridRow.actArrival;
                gridRow.actDeparture = matches[seen].departure || gridRow.actDeparture;
                // Ops Remarks: the call's remark from the OPS Remarks screen fills an empty box
                // only - whatever the user typed or saved here is kept, and the box stays editable
                if (!(gridRow.remarks || '').trim() && matches[seen].opsRemarks) {
                    gridRow.remarks = matches[seen].opsRemarks;
                }
                used[code] = seen + 1;
                filled[index] = true;
            }
        });

        var lastIndex = $scope.vesselVoyageDetails.length - 1;
        if (endCall && lastIndex > 0 && !filled[lastIndex]) {
            var lastRow = $scope.vesselVoyageDetails[lastIndex];
            lastRow.actArrival = endCall.arrival || lastRow.actArrival;
            lastRow.actDeparture = '';   // sailing from it belongs to the next voyage
            // shown beside the row when the vessel closed the rotation somewhere else
            var endCode = (endCall.portCode || '').trim();
            var lastCode = (lastRow.portName || '').trim();
            lastRow.actEndCallPort = (endCode === lastCode || (endCall.portIso || '').trim() === lastCode) ? '' : endCode;
        }

        $scope.deriveActualDays();
    };

    /* 'DD/MM/YYYY HH:MI' as written by the arrival & departure reports. */
    $scope.parseReportDate = function(text) {
        var match = /^(\d{2})\/(\d{2})\/(\d{4})\s+(\d{2}):(\d{2})$/.exec((text || '').trim());
        if (!match) return null;
        return new Date(+match[3], +match[2] - 1, +match[1], +match[4], +match[5]);
    };

    /*
     * Port day = EOSP to BOSP at that call - arrival at the harbour through to the
     *            start of the next sea passage, so any wait at anchorage counts as port time.
     * Sea day  = BOSP at the previous call to EOSP at this one.
     * Both come straight off the arrival & departure reports, so neither is keyed.
     */
    $scope.deriveActualDays = function() {
        var DAY = 1000 * 60 * 60 * 24;
        var previousSailed = null;

        angular.forEach($scope.vesselVoyageDetails, function(row) {
            var berthed = $scope.parseReportDate(row.actArrival);
            var sailed = $scope.parseReportDate(row.actDeparture);

            if (berthed && sailed && sailed >= berthed) {
                row.actPortdays = Math.round(((sailed - berthed) / DAY) * 100) / 100;
            }
            if (berthed && previousSailed && berthed >= previousSailed) {
                row.actSeadays = Math.round(((berthed - previousSailed) / DAY) * 100) / 100;
            }
            if (sailed) previousSailed = sailed;
        });

        $scope.deriveActualDistanceAndSpeed();
    };

    /*
     * Distance sailed is the standard leg distance out of distance_master, which is what the
     * proforma line already carries - so the actual leg distance is that same figure.
     * Speed then falls out of it: distance / sea days actually taken.
     */
    $scope.deriveActualDistanceAndSpeed = function() {
        angular.forEach($scope.vesselVoyageDetails, function(row) {
            var distance = Number(row.distance) || 0;
            if (distance > 0) row.actDistance = distance;

            var seaDays = Number(row.actSeadays) || 0;
            if (distance > 0 && seaDays > 0) {
                // knots = miles / (days x 24)
                row.actSpeed = Math.round((distance / (seaDays * 24)) * 100) / 100;
            }
        });
    };



    var actualsTimer = null;
    $scope.$watchGroup(['vesselSummary.poc', 'vesselVoyageDetails', 'vesselSummary.voyageNo'], function() {
        $scope.prepareDynamicLayout();

        // debounced - the voyage number is typed a character at a time
        if (actualsTimer) $timeout.cancel(actualsTimer);
        actualsTimer = $timeout(function() { $scope.loadActuals(); }, 600);
    });
 
  
    /* The Voyage Est Summary panel (and its calculateManifest) was removed from the MODEL SHIP
       tab on 26-Oct-2026 - ticket MOTKT05102026944. */

// Add POC

    $scope.initDatePicker = function(index) {
        if (index !== 0) return; 
        $timeout(function() {
            var el = $('#arrivalInput0'); 
            if (el.length > 0) {
                el.datetimepicker({
                    format: 'DD/MM/YYYY HH:mm',
                    autoclose: true
                }).on("dp.change", function(e) {
                    $scope.$apply(function() {
                        $scope.vesselVoyageDetails[0].arrival = e.date.format('DD/MM/YYYY HH:mm');
                        $scope.calculateVoyageDates();
                    });
                });
            }
        }, 800);
    };
    
    $scope.distanceChanged = function(index) {
        var row = $scope.service.proformadetails[index];
        if (index > 0 && parseFloat(row.distance) > 0 && parseFloat(row.speed) > 0) {
            // FIX: Wrap in Number() to keep it a numeric type
        	row.seadays = Number(((parseFloat(row.distance) / parseFloat(row.speed) / 24) + 0.1).toFixed(2));
        } else {
            row.seadays = 0;
        }
        $scope.calculateProformaTotals();
    };
    
    $scope.speedChanged = function(index) {
        $scope.distanceChanged(index); 
    };

    $scope.calculateProformaTotals = function() {
        var totalDist = 0, totalStay = 0, totalSteam = 0;
        angular.forEach($scope.service.proformadetails, function(row, index) {
            totalDist += parseFloat(row.distance || 0);
            totalSteam += parseFloat(row.seadays || 0);
            // Skip last port stay logic
            if (index < $scope.service.proformadetails.length - 1) {
                totalStay += parseFloat(row.portstay || 0);
            }
        });
        // FIX: Convert fixed strings back to Numbers
        $scope.service.distanceIn = Number(totalDist.toFixed(2));
        $scope.service.portstay = Number(totalStay.toFixed(2));
        $scope.service.seadays = Number(totalSteam.toFixed(2));
    };
    
    
    $scope.addDaysToDate = function(baseDateStr, daysToAdd) {
        if (!baseDateStr || isNaN(daysToAdd)) return '';
        
        
        var dateTimeParts = baseDateStr.split(' ');
        var dateParts = dateTimeParts[0].split('/');
        var timeParts = dateTimeParts[1] ? dateTimeParts[1].split(':') : [0, 0];

        // Constructor: year, month (0-indexed), day, hours, minutes
        var date = new Date(dateParts[2], dateParts[1] - 1, dateParts[0], timeParts[0] || 0, timeParts[1] || 0);
        
        if (isNaN(date.getTime())) return '';

        // Add milliseconds (days * 24 * 60 * 60 * 1000)
        date.setTime(date.getTime() + (parseFloat(daysToAdd) * 86400000));
        
        // Return formatted string
        return $filter('date')(date, 'dd/MM/yyyy HH:mm'); 
    };

    // Cascading Logic: Triggered when First Arrival changes 
    $scope.calculateVoyageDates = function() {
        if (!$scope.vesselVoyageDetails || $scope.vesselVoyageDetails.length === 0) return;

        angular.forEach($scope.vesselVoyageDetails, function(row, index) {
            if (index === 0) {
                if (row.arrival && row.arrival.length >= 10) { 
                    row.departure = $scope.addDaysToDate(row.arrival, row.portdays);
                }
            } else {
                var prevRow = $scope.vesselVoyageDetails[index - 1];
                
                if (prevRow.departure) {
                    row.arrival = $scope.addDaysToDate(prevRow.departure, row.seadays);
                    
                    row.departure = $scope.addDaysToDate(row.arrival, row.portdays);
                }
            }
        });
        
     // 2. NEW: Calculate R/V DAYS (Last Arrival - First Arrival)
        var firstRow = $scope.vesselVoyageDetails[0];
        var lastRow = $scope.vesselVoyageDetails[$scope.vesselVoyageDetails.length - 1];

        var seaDays = Number($scope.getVoyageTotal('seadays')) || 0;
        var portDays = Number($scope.getVoyageTotal('portdays')) || 0;

        $scope.vesselSummary.rvdays = Number((seaDays + portDays).toFixed(2));
    };
    
    
$scope.addPorts = function() {
    if ($scope.savedPortArray && $scope.savedPortArray.length > 0) {

    	$scope.dialogPorts = angular.copy($scope.savedPortArray);
    } else if ($scope.vesselSummary.poc) {

    	var ports = $scope.vesselSummary.poc.split(' - ');
        $scope.dialogPorts = [];

        if (ports.length > 1 && ports[0] === ports[ports.length - 1]) {
            ports.pop();
        }
        angular.forEach(ports, function(p, index) {
            $scope.dialogPorts.push({
                sequence: index + 1,
                port: p,
                select: false
            });
        });
    } else {

    	$scope.dialogPorts = [
            { sequence: 1, port: '', select: false },
            { sequence: 2, port: '', select: false }
        ];
    }

    ngDialog.open({
        template: 'port_addition',
        scope: $scope,
        className: 'ngdialog-theme-default custom-width-800'
    });
};




$scope.addRow = function() {

    var len = $scope.dialogPorts.length;

    $scope.dialogPorts.push({
        sequence: len + 1,
        port: '',
        select: false
    });
};



$scope.checkFlag = false;
$scope.removeRow = function() {

    $scope.dialogPorts = $scope.dialogPorts
        .filter(row => !row.select);

    // Reset sequence numbers
    $scope.dialogPorts.forEach(function(row, index) {
        row.sequence = index + 1;
    });
};

$scope.saveportcost = function () {
    var validPorts = $scope.dialogPorts.filter(p => p.port);
    if (validPorts.length < 2) {
        logger.logWarning("Minimum 2 ports required");
        return;
    }

    $scope.savedPortArray = angular.copy($scope.dialogPorts);
    var portNames = validPorts.map(p => p.port);
    var displayNames = angular.copy(portNames);
   // displayNames.push(displayNames[0]); // Closing the loop
    $scope.vesselSummary.poc = displayNames.join(' - ');

    $scope.service.portfromto = [];
    for (var i = 0; i < displayNames.length - 1; i++) {
        $scope.service.portfromto.push({
            fromport: displayNames[i],
            toport: displayNames[i + 1]
        });
    }

    $http.post('app/portrotation/getproformadetails', $scope.service).success(function(data) {
        var legsData = data.lServiceBean;
        $scope.service.proformadetails = [];

        angular.forEach(displayNames, function(name, index) {
            var row = {
                portName: name,
                distance: 0,
                speed: index === 0 ? 0 : 14,
                portstay: 0,
                seadays: 0,
                eca: 0, weather: 0, portCharge: 0
            };

            if (index > 0) {
                var leg = legsData[index - 1];
                if (leg) {
                    // This is where the real backend distance comes from
                    row.distance = Number(parseFloat(leg.distance || 0).toFixed(2));
                    row.speed = Number(parseFloat(leg.speed || 14).toFixed(2));
                    row.portstay = Number(parseFloat(leg.portstay || 0).toFixed(2));
                    
                    if (row.speed > 0) {
                        row.seadays = Number(((row.distance / row.speed / 24) + 0.1).toFixed(2));
                    }
                }
            }
            $scope.service.proformadetails.push(row);
        });

        $scope.calculateProformaTotals();
        ngDialog.close(); 
        
        // Pass 'true' to indicate these are FRESH distances from backend
        $scope.adddetails($scope.service, true); 
        
    }).error(function(data) {
        logger.logError("Error fetching distances from backend.");
    });
};


$scope.closeDialog = function () {
    ngDialog.close();
};

// Details Dialog

$scope.adddetails = function(service, isFreshFetch) {
    if (!isFreshFetch && $scope.vesselVoyageDetails && $scope.vesselVoyageDetails.length > 0) {
        $scope.service.proformadetails = angular.copy($scope.vesselVoyageDetails);
        
        angular.forEach($scope.service.proformadetails, function(row) {
            row.portstay = row.portdays; 
        });
    }
    
    ngDialog.open({
        template: 'Proforma_details',
        scope: $scope,
        className: 'ngdialog-theme-default custom-width-1000'
    });
};

$scope.saveprofo = function(serviceBean) {

	$scope.vesselVoyageDetails = angular.copy($scope.service.proformadetails);

    angular.forEach($scope.vesselVoyageDetails, function(row, index) {
        row.distance = Number(row.distance || 0);
        row.speed = Number(row.speed || 0);
        row.seadays = Number(parseFloat(row.seadays || 0).toFixed(2));
        
        // Force last port stay to 0 as requested
        if (index === $scope.vesselVoyageDetails.length - 1) {
            row.portdays = 0;
        } else {
            row.portdays = Number(row.portstay || 0);
        }
    });

    $scope.calculateVoyageDates(); 
    ngDialog.close();
    logger.logSuccess("Table updated from Dialog.");
};



//edit

var voyageEstId = $stateParams.voyageEstId || $location.search().voyageEstId; 
$scope.isEdit = !!voyageEstId;
// tab 1 detail sections: open on a new forecast (they are being keyed), closed on an existing one
$scope.sec = { ports: !$scope.isEdit, bunker: !$scope.isEdit, gp: !$scope.isEdit };

// --- 2. Fetch Data for Edit ---
if ($scope.isEdit) {
    $http.get('voyage/voyageEstimation/edit?id=' + voyageEstId).success(function(data) {
        if (data.success) {
            $scope.vesselSummary = data.header;
            
            $http.post('app/commonUtility/voyageList?vesselCode=' + $scope.vesselSummary.vesselCode)
                .success(function(datas) {
                    $scope.voyageList = datas;
                });

            $scope.vesselVoyageDetails = data.portDetails;
            $scope.sectorLegs = data.sectorLegs;
            
            $scope.prepareDynamicLayout();
            
            $timeout(function() {
                if (data.matrixData && data.matrixData.length > 0) {
                    angular.forEach($scope.dynamicRows, function(row) {
                        var savedRow = data.matrixData.find(r => r.polCode === row.code);
                        if (savedRow) {
                        	row.data.opsTeu = savedRow.opsTeu || 0;
                            row.data.opsTon = savedRow.opsTon || 0;
                            row.remarks = savedRow.remarks || '';             // Sales remarks
                            row.tradeRemarks = savedRow.tradeRemarks || '';

                            row.cells = savedRow.cells;
                            $scope.normalizeCells(row);
                            $scope.calculateManual(row);
                        }
                    });
                }

                // 3. Fix sector leg indices
                $timeout(function () {
                    angular.forEach($scope.sectorLegs, function (leg) {
                        leg.polIndex = leg.polIndex;
                        leg.podIndex = leg.podIndex;
                    });
                });

                // sailed figures last - the saved matrix has just replaced every cell
                $scope.loadActuals();
            }, 500);
        }
    });
}


// VERSIONS (MOTKT23092026932)

/* the Vessel field shows the full name; the model keeps the vessel code */
$scope.vesselNameOf = function(code) {
    if (!code) return '';
    var vessel = ($scope.vesselList || []).find(function(v) { return v.id === code; });
    if (!vessel || !vessel.text) return code;
    // the list's text reads "MARZ-MARSALINER ZENITH" - keep the name only
    return vessel.text.indexOf(code + '-') === 0 ? vessel.text.substring(code.length + 1) : vessel.text;
};

/* "MRVI-2603" for the original, "MRVI-2603 (2)" for a copy */
$scope.versionName = function() {
    var n = parseInt($scope.vesselSummary.versionNo, 10) || 0;
    return ($scope.vesselSummary.voyageNo || '') + (n > 0 ? ' (' + n + ')' : '');
};

/* Copies the SAVED forecast into the next version and opens the copy. */
$scope.duplicateVersion = function() {
    if (!$scope.isEdit) return;
    if (!confirm('Create a new version of ' + $scope.versionName() + '?\nThe last saved figures are copied - save first to include unsaved changes.')) return;

    $http.post('voyage/voyageEstimation/duplicate?id=' + encodeURIComponent(voyageEstId)).success(function(result) {
        if (result.success && result.header) {
            logger.logSuccess(($scope.vesselSummary.voyageNo || '') + ' (' + result.header.versionNo + ') created.');
            // url(), not path(): drop the source's ?voyageEstId so only the copy's id is in the address
            $location.url('/operations/voyage/VoyageEstimationEdit/' + result.header.voyageEstId);
        } else {
            logger.logError(result.message || "Could not duplicate the forecast.");
        }
    }).error(function() {
        logger.logError("Error Please Try Again");
    });
};

/* One Final per voyage - marking this one clears the voyage's previous Final. */
$scope.finalizeVersion = function() {
    if (!$scope.isEdit) return;
    if (!confirm('Mark ' + $scope.versionName() + ' as the Final version? Performance Tracker will use it.')) return;

    $http.post('voyage/voyageEstimation/finalize?id=' + encodeURIComponent(voyageEstId)).success(function(result) {
        if (result.success) {
            logger.logSuccess($scope.versionName() + ' marked as Final.');
            $scope.vesselSummary.finalVersion = true;
        } else {
            logger.logError(result.message || "Could not finalize the forecast.");
        }
    }).error(function() {
        logger.logError("Error Please Try Again");
    });
};

// SAVE

/*
 * One payload shape for both Save and Export, so the workbook can never drift
 * from what is stored. Proforma and actual figures travel together.
 */
$scope.buildPayload = function() {
    return {
        // 1. Header & Summary Manual Fields
        header: {
        	voyageEstId: $scope.isEdit ? voyageEstId : null,
            vesselCode: $scope.vesselSummary.vesselCode,
            voyageNo: $scope.vesselSummary.voyageNo,
            poc: $scope.vesselSummary.poc,
            rvdays: $scope.vesselSummary.rvdays,
            charter_hire: $scope.vesselSummary.charter_hire,
            eff_teu: $scope.vesselSummary.eff_teu,
            eff_teu_weight: $scope.vesselSummary.eff_teu_weight,
            // Bunker Manual Inputs
            vlsoSea: $scope.vesselSummary.vlsoSea,
            vlsoPort: $scope.vesselSummary.vlsoPort,
            vlsoPrice: $scope.vesselSummary.vlsoPrice,
            mgoSea: $scope.vesselSummary.mgoSea,
            mgoPort: $scope.vesselSummary.mgoPort,
            mgoPrice: $scope.vesselSummary.mgoPrice,
            // GP ladder - the levels are keyed, the R/V slot costs ride along for the export
            gp1: $scope.vesselSummary.gp1,
            rvSlotCost1: $scope.getRvSlotCost($scope.vesselSummary.gp1),
            gp2: $scope.vesselSummary.gp2,
            rvSlotCost2: $scope.getRvSlotCost($scope.vesselSummary.gp2),
            gp3: $scope.vesselSummary.gp3,
            rvSlotCost3: $scope.getRvSlotCost($scope.vesselSummary.gp3),
            gp4: $scope.vesselSummary.gp4,
            rvSlotCost4: $scope.getRvSlotCost($scope.vesselSummary.gp4),
            gp5: $scope.vesselSummary.gp5,
            rvSlotCost5: $scope.getRvSlotCost($scope.vesselSummary.gp5),
            // Final Manual Charges
            otherCharge: $scope.vesselSummary.otherCharge,
            ewri: $scope.vesselSummary.ewri,
            misc: $scope.vesselSummary.misc,
            // no longer on screen - passed back unchanged so a saved figure is never lost
            roundOffCost: $scope.vesselSummary.roundOffCost,
            serviceType: $scope.vesselSummary.serviceType || 'OWN',
            salesRemarks: $scope.vesselSummary.salesRemarks,
            tradeRemarks: $scope.vesselSummary.tradeRemarks,
            opsRemarks: $scope.vesselSummary.opsRemarks,
            // the list page shows P&L - Actuals as at this save; blank until anything has sailed
            actPl: ($scope.actualsInfo.loaded || $scope.actualsInfo.costingLoaded)
                   ? Math.round($scope.getPlActual() * 100) / 100 : null,
            // Actuals keyed once the voyage has sailed
            actRvdays: $scope.vesselSummary.actRvdays,
            actVlsoSea: $scope.vesselSummary.actVlsoSea,
            actVlsoPort: $scope.vesselSummary.actVlsoPort,
            actVlsoPrice: $scope.vesselSummary.actVlsoPrice,
            actMgoSea: $scope.vesselSummary.actMgoSea,
            actMgoPort: $scope.vesselSummary.actMgoPort,
            actMgoPrice: $scope.vesselSummary.actMgoPrice,
            actOtherCharge: $scope.vesselSummary.actOtherCharge,
            actEwri: $scope.vesselSummary.actEwri,
            actMisc: $scope.vesselSummary.actMisc,
            actRoundOffCost: $scope.vesselSummary.actRoundOffCost,
            // Export only - the actuals exactly as displayed, so the workbook matches the screen
            actVlsoCons: $scope.getVlsoConsAct(),
            actMgoCons: $scope.getMgoConsAct(),
            actBunkerCost: $scope.getBunkerCostAct(),
            actTtlHire: $scope.getTtlHireAct(),
            actPortChargeTotal: $scope.getPortChargeAct(),
            actCreditNote: $scope.getCreditNoteAct()
        },

        // 2. Main Voyage Table (Manual Port Details)
        portDetails: $scope.vesselVoyageDetails.map(function(item) {
            return {
                portName: item.portName,
                distance: item.distance,
                eca: item.eca,
                weather: item.weather,
                speed: item.speed,
                seadays: item.seadays,
                portdays: item.portdays,
                portCharge: item.portCharge,
                arrival: item.arrival,
                departure: item.departure,
                actDistance: item.actDistance,
                actEca: item.actEca,
                actWeather: item.actWeather,
                actSpeed: item.actSpeed,
                actSeadays: item.actSeadays,
                actPortdays: item.actPortdays,
                actPortCharge: item.actPortCharge,
                actArrival: item.actArrival,
                actDeparture: item.actDeparture,
                remarks: item.remarks
            };
        }),

     //  3. Sectorial Legs
        sectorLegs: $scope.sectorLegs.map(function(s) {
            return {
                direction: s.direction,
                polIndex: s.polIndex,
                podIndex: s.podIndex,
                calculatedPercent: s.calculatedPercent,
                // export only - the rates as the screen shows them
                minSlotRateBreak: Math.round($scope.getLegRate(s, null) * 100) / 100,
                minSlotRates: $scope.gpLevels.map(function(gp) {
                    return Math.round($scope.getLegRate(s, gp) * 100) / 100;
                })
            };
        }),

        // 4. Tab 2 Worksheet (Matrix) - forecast, sailed figures and the row's Sales / Trade remarks
        matrixData: $scope.dynamicRows.map(function(row) {
            return {
                polCode: row.code,
                opsTeu: row.data.opsTeu,
                opsTon: row.data.opsTon,
                remarks: row.remarks,
                tradeRemarks: row.tradeRemarks,
                cells: row.cells
            };
        })
    };
};

$scope.saveAll = function() {

	if (!$scope.vesselSummary.vesselCode || !$scope.vesselSummary.voyageNo) {
        logger.logError("Please select a Vessel and Voyage before saving.");
        return;
    }

	var estimationPayload = $scope.buildPayload();

    // Send to Backend
	var url = $scope.isEdit ? 'voyage/voyageEstimation/update' : 'voyage/voyageEstimation/save';

    $http.post(url, estimationPayload).then(function(response) {
        if (response.data.success) {
            logger.logSuccess($scope.isEdit ? "Updated successfully!" : "Saved successfully!");
            $location.path("/operations/voyage/VoyageEstimationlist");
        } else {
            logger.logError(response.data.message);
        }
    });
    
		};
		
		
		/* ==========================================================
		 * REPORT TABS (MOTKT05102026944, point 10)
		 * Freight Manifest, Cost Validation, Bunker, Voyage Profitability, Off Hire and
		 * Port Productivity, view-only, for one voyage of the forecast's vessel. Each tab
		 * has its own controller (VoyageEstimationReportTabs.js); this controller only
		 * keeps what they share: the voyage picked, the open tab and what was fetched.
		 * rpt.active is '' on the two forecast tabs - Update All / Export / Cancel show only then.
		 * ========================================================== */

		$scope.rpt = { active: '', voyage: '', cache: {}, busy: {} };

		/* the forecast's own voyage, e.g. MARZ-2604 (the estimate may hold just 2604) */
		$scope.rptDefaultVoyage = function() {
		    var vessel = ($scope.vesselSummary.vesselCode || '').trim();
		    var voyage = ($scope.vesselSummary.voyageNo || '').trim();
		    if (!voyage) return '';
		    return (voyage.indexOf('-') >= 0 || !vessel) ? voyage : vessel + '-' + voyage;
		};

		/* only voyages of the forecast's vessel; the forecast's voyage is always offered */
		$scope.rptVoyageOptions = function() {
		    var list = ($scope.voyageList || []).map(function(v) { return v.id; });
		    var own = $scope.rptDefaultVoyage();
		    if (own && list.indexOf(own) === -1) list.unshift(own);
		    if (!angular.equals(list, $scope.rptVoyageCache)) $scope.rptVoyageCache = list;
		    return $scope.rptVoyageCache;
		};

		/* tab select: '' for the two forecast tabs, a report key for the others */
		$scope.openReport = function(key) {
		    $scope.rpt.active = key;
		    if (key && !$scope.rpt.voyage) $scope.rpt.voyage = $scope.rptDefaultVoyage();
		};

		$scope.exportExcel = function() {
		    if (!$scope.vesselSummary.vesselCode || !$scope.vesselSummary.voyageNo) {
		        logger.logError("Please select a Vessel and Voyage before exporting.");
		        return;
		    }

		    // 1. Same payload the screen saves, so the workbook mirrors the screen
		    var exportPayload = $scope.buildPayload();

		    // 2. Send the request
		    $http.post('voyage/voyageEstimation/exportExcel', exportPayload).success(function(data) {
		        // Since your Java code returns a boolean `true` when file is written
		        if (data === true || data.success === true) { 
		            logger.logSuccess("Excel Generated! Downloading...");
		            
		            // 3. Trigger Download from the Server Path
		            // Adjust the URL depending on your application context path
		            var downloadUrl = "assets/excelDocument/VoyageEstimation.xls";
		            
		            // Create a hidden link and click it to download
		            var link = document.createElement('a');
		            link.href = downloadUrl;
		            link.download = 'VoyageEstimation.xls';
		            document.body.appendChild(link);
		            link.click();
		            document.body.removeChild(link);

		        } else {
		            logger.logError("Failed to generate Excel document.");
		        }
		    }).error(function() {
		        logger.logError("Error communicating with the server during export.");
		    });
		};

});
