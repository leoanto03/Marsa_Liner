<div class="wrapper-md cd-page">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body">

			<div class="cd-head">
				<span class="cd-title"><i class="fa fa-globe"></i> Fleet position and voyage figures</span>
				<span class="cd-ason" ng-if="d"><i class="fa fa-clock-o"></i> As on {{d.asOn}}
					<a href="" class="cd-refresh" ng-click="load()" title="Refresh"><i class="fa fa-refresh" ng-class="{'fa-spin': loading}"></i></a>
				</span>
			</div>

			<div class="cd-empty" ng-if="loading && !d">Loading the dashboard&hellip;</div>

			<div ng-if="d">

				<!-- ================= VESSEL CHIPS (name only; the status is on the Voyage status tile) ================= -->
				<div class="cd-chips">
					<button type="button" class="cd-chip" ng-class="{on: isFleet()}" ng-click="select('FLEET')">
						<span class="cd-chip-name">Fleet</span>
					</button>
					<button type="button" class="cd-chip" ng-repeat="x in d.vessels" ng-class="{on: sel === x.code}" ng-click="select(x.code)">
						<span class="cd-chip-name">{{x.name}}</span>
					</button>
				</div>

				<!-- ================= MAP (left, 60%) + KEY FIGURE TILES (right, 40%) ================= -->
				<!-- Placement is done by grid areas in chairmanDashboard.css, so the order below does not matter. -->
				<div class="cd-main">

				<!-- ================= KPI TILES: FLEET ================= -->
				<div class="cd-kpis" ng-if="isFleet()">
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-anchor"></i> Own fleet</div>
						<div class="cd-kv">{{d.fleet.vessels}} vessels</div>
						<div class="cd-ks">{{d.fleet.capacity | number:0}} TEU nominal</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-map-marker"></i> Positions</div>
						<div class="cd-kv">{{d.fleet.noonCount}} noon &middot; {{d.fleet.otherCount}} schedule</div>
						<div class="cd-ks">As on {{d.asOn}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-compass"></i> Movement</div>
						<div class="cd-kv">{{d.fleet.atSea}} sea &middot; {{d.fleet.atAnchor}} anchor &middot; {{d.fleet.inPort}} port</div>
						<div class="cd-ks">{{d.fleet.otherCount}} placed by schedule / reports</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-flag"></i> Next arrival</div>
						<div class="cd-kv">{{d.fleet.nextArrivalPort || '\u2013'}}</div>
						<div class="cd-ks" ng-if="d.fleet.nextArrivalPort">{{d.fleet.nextArrivalVessel}} &middot; {{d.fleet.nextArrivalEta}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-check-circle-o"></i> Reports</div>
						<div class="cd-kv">
							<span class="cd-pill" ng-class="d.fleet.overdueCount ? 'p-warn' : 'p-ok'">{{d.fleet.overdueCount ? d.fleet.overdueCount + ' overdue' : 'Up to date'}}</span>
						</div>
						<div class="cd-ks">{{d.fleet.overdueNames || 'All vessels reporting'}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-arrow-circle-up"></i> TEUs loaded</div>
						<div class="cd-kv">{{d.fleet.loaded | number:0}}</div>
						<div class="cd-ks">current voyages</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-arrow-circle-down"></i> TEUs discharged</div>
						<div class="cd-kv">{{d.fleet.discharged | number:0}}</div>
						<div class="cd-ks">current voyages</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-tachometer"></i> Utilization</div>
						<div class="cd-kv">
							<svg class="cd-donut" width="30" height="30" viewBox="0 0 30 30"><circle cx="15" cy="15" r="12" class="cd-donut-bg"/><circle cx="15" cy="15" r="12" class="cd-donut-fg" transform="rotate(-90 15 15)" ng-attr-stroke-dasharray="{{dash(d.fleet.utilNowPct)}}"/></svg>
							{{d.fleet.utilNowPct === null ? '\u2013' : d.fleet.utilNowPct + '% now'}}
						</div>
						<div class="cd-ks">{{d.fleet.onBoard | number:0}} TEU on board</div>
					</div>
				</div>

				<!-- ================= KPI TILES: VESSEL ================= -->
				<div class="cd-kpis" ng-if="!isFleet() && v()">
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-anchor"></i> Vessel</div>
						<div class="cd-kv">{{v().name}}</div>
						<div class="cd-ks">IMO {{v().imo || '\u2013'}} &middot; {{v().capacity | number:0}} TEU</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-compass"></i> Current voyage</div>
						<div class="cd-kv">{{v().voyageId}}</div>
						<div class="cd-ks">{{v().callsTotal}} calls &middot; {{v().callsDone}} done</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-map-marker"></i> Current location</div>
						<div class="cd-kv">{{v().locationLabel}}</div>
						<div class="cd-ks" title="{{v().locationNote}}">{{v().locationNote}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-flag"></i> Next port</div>
						<div class="cd-kv">{{v().nextPortName}}</div>
						<div class="cd-ks">{{v().nextPortEta}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-check-circle-o"></i> Voyage status</div>
						<div class="cd-kv"><span class="cd-pill p-{{v().statusTone}}">{{v().statusLabel}}</span></div>
						<div class="cd-ks" title="{{v().statusNote}}">{{v().statusNote}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-arrow-circle-up"></i> TEUs loaded</div>
						<div class="cd-kv">{{v().loaded | number:0}}</div>
						<div class="cd-ks">at {{v().portsLoaded}} port{{v().portsLoaded === 1 ? '' : 's'}} so far</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-arrow-circle-down"></i> TEUs discharged</div>
						<div class="cd-kv">{{v().discharged | number:0}}</div>
						<div class="cd-ks">{{v().portsDischarged ? 'at ' + v().portsDischarged + ' port' + (v().portsDischarged === 1 ? '' : 's') + ' so far' : 'none yet'}}</div>
					</div>
					<div class="cd-k">
						<div class="cd-kl"><i class="fa fa-tachometer"></i> Utilization</div>
						<div class="cd-kv">
							<svg class="cd-donut" width="30" height="30" viewBox="0 0 30 30"><circle cx="15" cy="15" r="12" class="cd-donut-bg"/><circle cx="15" cy="15" r="12" class="cd-donut-fg" transform="rotate(-90 15 15)" ng-attr-stroke-dasharray="{{dash(v().utilNowPct)}}"/></svg>
							{{v().utilNowPct === null ? '\u2013' : v().utilNowPct + '% now'}}
						</div>
						<div class="cd-ks">{{v().onBoard | number:0}} on board<span ng-if="v().utilAvgPct !== null"> &middot; voyage avg {{v().utilAvgPct | number:0}}%</span></div>
					</div>
				</div>

				<!-- ================= MAP ================= -->
				<div class="cd-card cd-map">
					<div id="cdMap" class="cd-map-canvas"></div>
					<div class="cd-map-tools" ng-show="!isFleet() && mapState === 'ready'">
						<button type="button" ng-class="{on: layers.route}" ng-click="toggleLayer('route')"><i class="fa fa-random"></i> Vessel route</button>
						<button type="button" ng-class="{on: layers.calls}" ng-click="toggleLayer('calls')"><i class="fa fa-map-marker"></i> Port calls</button>
					</div>
					<div class="cd-map-msg" ng-if="mapState === 'loading'">Loading the map&hellip;</div>
					<div class="cd-map-msg" ng-if="mapState === 'missing'">
						<b>Map library not installed.</b><br>
						Copy Leaflet 1.9 (<code>leaflet.js</code>, <code>leaflet.css</code> and the <code>images</code> folder)
						into <code>webapp/js/vendor/leaflet/</code>. Everything else on this screen works without it.
					</div>
					<div class="cd-map-note" ng-if="mapState === 'ready' && (landMissing || !d.portGeoReady)">
						<span ng-if="landMissing">Land outlines not installed: save <code>ne_50m_land.json</code> in <code>webapp/js/vendor/naturalearth/</code>.</span>
						<span ng-if="!d.portGeoReady">Port coordinates are not set up yet, so only noon-report positions are shown.</span>
					</div>
				</div>

				<div class="cd-legend" ng-if="isFleet()">
					<span><i class="cd-lg cd-lg-arrow"></i>Noon-report position</span>
					<span><i class="cd-lg cd-lg-ring"></i>Port pin from schedule / reports</span>
					<span><i class="cd-lg cd-lg-line cd-lg-trk"></i>Noon-report track</span>
					<span><i class="cd-lg cd-lg-line cd-lg-unc"></i>No report since</span>
					<span class="cd-legend-hint">Click a vessel to open it &middot; drag to move &middot; + / &minus; to zoom</span>
				</div>
				<div class="cd-legend" ng-if="!isFleet()">
					<span><i class="cd-lg cd-lg-dot cd-done"></i>Completed</span>
					<span><i class="cd-lg cd-lg-dot cd-cur"></i>Current</span>
					<span><i class="cd-lg cd-lg-dot cd-next"></i>Next</span>
					<span><i class="cd-lg cd-lg-dot cd-up"></i>Upcoming</span>
					<span><i class="cd-lg cd-lg-dot cd-warn"></i>No report / schedule only</span>
					<span><i class="cd-lg cd-lg-line cd-lg-done"></i>Sailed</span>
					<span><i class="cd-lg cd-lg-line cd-lg-up"></i>Planned</span>
					<span class="cd-legend-hint">Click a port number for its details &middot; drag to move &middot; + / &minus; to zoom</span>
				</div>

				</div><!-- /cd-main -->

				<!-- ================= TABS ================= -->
				<ul class="cd-tabs">
					<li ng-class="{on: tab === 'overview'}"><a href="" ng-click="setTab('overview')"><i class="fa fa-home"></i> Overview</a></li>
					<li ng-class="{on: tab === 'teus'}"><a href="" ng-click="setTab('teus')"><i class="fa fa-cubes"></i> TEUs</a></li>
					<li ng-class="{on: tab === 'revenue'}"><a href="" ng-click="setTab('revenue')"><i class="fa fa-money"></i> Revenue</a></li>
					<li ng-class="{on: tab === 'cost'}"><a href="" ng-click="setTab('cost')"><i class="fa fa-database"></i> Cost</a></li>
					<li ng-class="{on: tab === 'profit'}"><a href="" ng-click="setTab('profit')"><i class="fa fa-line-chart"></i> Profitability</a></li>
					<li ng-class="{on: tab === 'schedule'}"><a href="" ng-click="setTab('schedule')"><i class="fa fa-calendar"></i> Schedule</a></li>
				</ul>

				<div class="cd-body">

					<!-- ---------- OVERVIEW ---------- -->
					<div ng-if="tab === 'overview'">
						<div class="cd-card cd-pad">
							<div class="cd-h">Fleet at a glance</div>
							<table class="cd-t">
								<colgroup><col class="w23"><col class="w28"><col class="w22"><col class="w12"><col class="w15"></colgroup>
								<thead><tr><th>Vessel</th><th>Position</th><th>Next port</th><th class="n">On board</th><th>Status</th></tr></thead>
								<tbody>
									<tr ng-repeat="x in d.vessels" ng-class="{sel: sel === x.code}" ng-click="select(x.code)" class="cd-click">
										<td><div class="cd-strong">{{x.name}}</div><div class="cd-sub">{{x.voyageId}}</div></td>
										<td><div>{{x.overviewPosition}}</div><div class="cd-sub">{{x.overviewSource}}</div></td>
										<td><div>{{x.nextPortName}}</div><div class="cd-sub">{{x.nextPortEta}}</div></td>
										<td class="n"><div>{{x.onBoard | number:0}}</div><div class="cd-sub" ng-if="x.utilNowPct !== null">{{x.utilNowPct}}%</div></td>
										<td><span class="cd-pill p-{{x.overviewTone}}">{{x.overviewStatus}}</span></td>
									</tr>
								</tbody>
							</table>
						</div>
						<div class="cd-card cd-pad cd-gap">
							<div class="cd-h">Needs attention</div>
							<div class="cd-sub" ng-if="!d.attention.length">Nothing needs attention.</div>
							<div class="cd-att" ng-repeat="a in d.attention">
								<i class="fa" ng-class="a.tone === 'info' ? 'fa-info-circle cd-t-info' : (a.tone === 'bad' ? 'fa-exclamation-triangle cd-t-bad' : 'fa-exclamation-triangle cd-t-warn')"></i>
								<div><span class="cd-strong">{{a.vessel}}</span> &middot; {{a.text}}</div>
							</div>
						</div>
					</div>

					<!-- ---------- TEUs : one vessel ---------- -->
					<div ng-if="tab === 'teus' && !isFleet() && v()">
						<div class="cd-card cd-pad">
							<div class="cd-row">
								<div class="cd-h">TEUs by port call &middot; {{v().voyageId}}</div>
								<span class="cd-sub">Click a row to show it on the map</span>
							</div>
							<table class="cd-t">
								<colgroup><col class="w6"><col class="w33"><col class="w21"><col class="w13"><col class="w14"><col class="w13"></colgroup>
								<thead><tr><th>#</th><th>Port</th><th>Status</th><th class="n">Loaded</th><th class="n">Discharged</th><th class="n">On board</th></tr></thead>
								<tbody>
									<tr ng-repeat="c in v().calls" ng-class="{sel: c.seq === selCall[v().code]}" ng-click="selectCall(c.seq)" class="cd-click">
										<td>{{c.seq}}</td>
										<td><span class="cd-strong">{{c.portCode}}</span> <span class="cd-sub">{{c.portName}}</span></td>
										<td><span class="cd-pill p-{{st(c.status).tone}}">{{st(c.status).text}}</span></td>
										<td class="n">{{c.loaded === null ? '\u2013' : (c.loaded | number:0)}}</td>
										<td class="n">{{c.discharged | number:0}}<span class="cd-pl" ng-if="!isPassed(c) && c.discharged"> plan</span></td>
										<td class="n cd-strong">{{c.onBoard | number:0}}</td>
									</tr>
								</tbody>
								<tfoot>
									<tr><td></td><td>So far this voyage</td><td></td>
										<td class="n">{{v().loaded | number:0}}</td><td class="n">{{v().discharged | number:0}}</td>
										<td class="n">{{v().onBoard | number:0}} now</td></tr>
								</tfoot>
							</table>
						</div>

						<div class="cd-grid2 cd-gap">
							<div class="cd-card cd-pad">
								<div class="cd-h">On board after each call</div>
								<svg class="cd-chart" viewBox="0 0 380 212" ng-if="chart">
									<g ng-repeat="b in chart.bars" ng-if="b.seq === selCall[v().code]">
										<rect class="cd-bar-sel" ng-attr-x="{{b.bandX}}" ng-attr-y="{{chart.y0}}" ng-attr-width="{{b.bandW}}" ng-attr-height="{{chart.y1 - chart.y0 + 22}}" rx="4"/>
									</g>
									<g ng-repeat="t in chart.ticks">
										<line class="cd-grid" ng-attr-x1="{{chart.x0}}" ng-attr-x2="{{chart.x1}}" ng-attr-y1="{{t.y}}" ng-attr-y2="{{t.y}}"/>
										<text class="cd-axis" ng-attr-x="{{chart.x0 - 6}}" ng-attr-y="{{t.y + 4}}" text-anchor="end">{{t.label | number:0}}</text>
									</g>
									<g ng-if="chart.capY !== null">
										<line class="cd-cap" ng-attr-x1="{{chart.x0}}" ng-attr-x2="{{chart.x1}}" ng-attr-y1="{{chart.capY}}" ng-attr-y2="{{chart.capY}}"/>
										<text class="cd-cap-label" ng-attr-x="{{chart.x1}}" ng-attr-y="{{chart.capY - 4}}" text-anchor="end">Capacity {{chart.capacity | number:0}}</text>
									</g>
									<g ng-repeat="b in chart.bars" class="cd-click" ng-click="selectCall(b.seq)">
										<rect ng-if="b.passed && b.darkH > 0" class="cd-bar-dark" ng-attr-x="{{b.x}}" ng-attr-y="{{b.darkY}}" ng-attr-width="{{b.w}}" ng-attr-height="{{b.darkH}}"/>
										<rect ng-if="b.passed && b.lightH > 0" class="cd-bar-light" ng-attr-x="{{b.x}}" ng-attr-y="{{b.lightY}}" ng-attr-width="{{b.w}}" ng-attr-height="{{b.lightH}}"/>
										<rect ng-if="!b.passed && b.ob > 0" class="cd-bar-plan" ng-attr-x="{{b.x}}" ng-attr-y="{{b.lightY}}" ng-attr-width="{{b.w}}" ng-attr-height="{{chart.y1 - b.lightY}}"/>
										<text class="cd-bar-val" ng-attr-x="{{b.cx}}" ng-attr-y="{{b.labelY}}" text-anchor="middle">{{b.ob | number:0}}</text>
										<text class="cd-axis-x" ng-class="{'cd-strong': b.seq === selCall[v().code]}" ng-attr-x="{{b.cx}}" ng-attr-y="{{chart.y1 + 15}}" text-anchor="middle">{{b.code}}</text>
									</g>
									<line class="cd-baseline" ng-attr-x1="{{chart.x0}}" ng-attr-x2="{{chart.x1}}" ng-attr-y1="{{chart.y1}}" ng-attr-y2="{{chart.y1}}"/>
								</svg>
								<div class="cd-legend cd-legend-tight">
									<span><i class="cd-lg cd-lg-sq cd-sq-dark"></i>Already on board</span>
									<span><i class="cd-lg cd-lg-sq cd-sq-light"></i>Loaded here</span>
									<span><i class="cd-lg cd-lg-sq cd-sq-plan"></i>Planned</span>
								</div>
							</div>

							<div class="cd-card cd-pad cd-detail" ng-if="selectedCall()">
								<div class="cd-detail-title"><i class="fa fa-map-marker"></i> {{selectedCall().portName}} <span class="cd-sub">&middot; call {{selectedCall().seq}}</span></div>
								<div class="cd-sub cd-detail-sub">{{selectedCall().portCode}}<span ng-if="selectedCall().country"> &middot; {{selectedCall().country}}</span></div>
								<div class="cd-dr"><span>Loaded here</span><span>{{selectedCall().loaded === null ? 'not entered yet' : (selectedCall().loaded | number:0)}}</span></div>
								<div class="cd-dr"><span>Discharged here</span><span>{{selectedCall().discharged | number:0}}<span class="cd-pl" ng-if="!isPassed(selectedCall()) && selectedCall().discharged"> planned</span></span></div>
								<div class="cd-dr"><span>On board after</span><span class="cd-strong">{{selectedCall().onBoard | number:0}}</span></div>
								<div class="cd-dr"><span>{{selectedCall().ata ? 'Arrived' : 'Arrival (plan)'}}</span><span>{{selectedCall().ata || selectedCall().eta || '\u2013'}}</span></div>
								<div class="cd-dr"><span>Berthed</span><span>{{selectedCall().atb || '\u2013'}}</span></div>
								<div class="cd-dr"><span>{{selectedCall().atd ? 'Sailed' : 'Departure (plan)'}}</span><span>{{selectedCall().atd || selectedCall().etd || '\u2013'}}</span></div>
								<div class="cd-dr"><span>Waiting</span><span>{{selectedCall().waiting || '\u2013'}}</span></div>
								<div class="cd-dr"><span>Status</span><span><span class="cd-pill p-{{st(selectedCall().status).tone}}">{{st(selectedCall().status).text}}</span></span></div>
							</div>
						</div>

						<div class="cd-card cd-pad cd-gap">
							<div class="cd-h">Voyage progress &middot; TEUs on board</div>
							<div class="cd-prog">
								<span class="cd-prog-step" ng-repeat="c in v().calls">
									<i class="fa fa-angle-right cd-prog-arrow" ng-if="!$first"></i>
									<button type="button" class="cd-pi" ng-class="{on: c.seq === selCall[v().code]}" ng-click="selectCall(c.seq)">
										<i class="cd-sd" ng-style="st(c.status).solid ? {'background': st(c.status).color} : {'border': '2px solid ' + st(c.status).color}"></i>
										<span>{{c.portCode}}</span>
										<b>{{c.onBoard | number:0}}</b>
									</button>
								</span>
							</div>
						</div>

						<div class="cd-foot"><i class="fa fa-info-circle"></i>
							Loaded and discharged come from the loading summary. On board = TEUs on the vessel when it leaves the port.
							Future ports show cargo already on board for them; new loads appear once entered.
						</div>
					</div>

					<!-- ---------- TEUs : fleet ---------- -->
					<div ng-if="tab === 'teus' && isFleet()">
						<div class="cd-card cd-pad">
							<div class="cd-h">TEUs by vessel &middot; current voyages</div>
							<table class="cd-t">
								<colgroup><col class="w22"><col class="w12"><col class="w13"><col class="w12"><col class="w12"><col class="w17"><col class="w12"></colgroup>
								<thead><tr><th>Vessel</th><th class="n">Loaded</th><th class="n">Discharged</th><th class="n">On board</th><th class="n">Capacity</th><th>Utilization now</th><th class="n">Voyage avg</th></tr></thead>
								<tbody>
									<tr ng-repeat="x in d.vessels" ng-click="select(x.code)" class="cd-click">
										<td><div class="cd-strong">{{x.name}}</div><div class="cd-sub">{{x.voyageId}}</div></td>
										<td class="n">{{x.loaded | number:0}}</td>
										<td class="n">{{x.discharged | number:0}}</td>
										<td class="n cd-strong">{{x.onBoard | number:0}}</td>
										<td class="n">{{x.capacity | number:0}}</td>
										<td><div class="cd-sub">{{x.utilNowPct === null ? '\u2013' : x.utilNowPct + '%'}}</div><div class="cd-bar"><i ng-style="{width: (x.utilNowPct || 0) + '%'}"></i></div></td>
										<td class="n">{{x.utilAvgPct === null ? '\u2013' : (x.utilAvgPct | number:0) + '%'}}</td>
									</tr>
								</tbody>
								<tfoot>
									<tr><td>Fleet</td><td class="n">{{d.fleet.loaded | number:0}}</td><td class="n">{{d.fleet.discharged | number:0}}</td>
										<td class="n">{{d.fleet.onBoard | number:0}}</td><td class="n">{{d.fleet.capacity | number:0}}</td>
										<td>{{d.fleet.utilNowPct === null ? '\u2013' : d.fleet.utilNowPct + '%'}}</td><td class="n">&ndash;</td></tr>
								</tfoot>
							</table>
						</div>
					</div>

					<!-- ---------- REVENUE / COST / PROFITABILITY (to be filled later) ---------- -->
					<div ng-if="tab === 'revenue' || tab === 'cost' || tab === 'profit'" class="cd-placeholder">
						<i class="fa" ng-class="tab === 'revenue' ? 'fa-money' : (tab === 'cost' ? 'fa-database' : 'fa-line-chart')"></i>
						<div>
							<div class="cd-h">{{tab === 'revenue' ? 'Revenue' : (tab === 'cost' ? 'Cost' : 'Profitability')}} &middot; to be filled later</div>
							<div class="cd-sub">The tab stays in place so the layout won't change. Ideas to agree:</div>
							<ul ng-if="tab === 'revenue'">
								<li>Freight invoiced vs still to invoice, by port</li>
								<li>Revenue per TEU</li>
								<li>Top customers on this voyage</li>
							</ul>
							<ul ng-if="tab === 'cost'">
								<li>Charter hire, bunker, port and agency cost</li>
								<li>Cost per TEU</li>
								<li>Estimate vs posted</li>
							</ul>
							<ul ng-if="tab === 'profit'">
								<li>Voyage P&amp;L and margin</li>
								<li>Same figures as the Voyage Profitability report</li>
								<li>Pre-voyage estimate vs actual</li>
							</ul>
						</div>
					</div>

					<!-- ---------- SCHEDULE : one vessel ---------- -->
					<div ng-if="tab === 'schedule' && !isFleet() && v()">
						<div class="cd-card cd-pad">
							<div class="cd-row">
								<div class="cd-h">Port rotation &middot; {{v().voyageId}}</div>
								<span class="cd-sub"><span class="cd-pl">Italic</span> = planned, others = actual</span>
							</div>
							<table class="cd-t">
								<colgroup><col class="w5"><col class="w24"><col class="w15"><col class="w14"><col class="w15"><col class="w10"><col class="w17"></colgroup>
								<thead><tr><th>#</th><th>Port</th><th>Arrival</th><th>Berthed</th><th>Departure</th><th class="n">Waiting</th><th>Status</th></tr></thead>
								<tbody>
									<tr ng-repeat="c in v().calls" ng-class="{sel: c.seq === selCall[v().code]}" ng-click="selectCall(c.seq)" class="cd-click">
										<td>{{c.seq}}</td>
										<td><span class="cd-strong">{{c.portCode}}</span> <span class="cd-sub">{{c.portName}}</span></td>
										<td><span ng-if="c.ata">{{c.ata}}</span><span class="cd-pl" ng-if="!c.ata">{{c.eta || '\u2013'}}</span></td>
										<td>{{c.atb || '\u2013'}}</td>
										<td><span ng-if="c.atd">{{c.atd}}</span><span class="cd-pl" ng-if="!c.atd">{{c.etd || '\u2013'}}</span></td>
										<td class="n">{{c.waiting || '\u2013'}}</td>
										<td><span class="cd-pill p-{{st(c.status).tone}}">{{st(c.status).text}}</span></td>
									</tr>
								</tbody>
							</table>
							<div class="cd-sub cd-gap-s">Planned = latest voyage schedule. Actual = arrival and departure reports. Waiting = arrival to berthing.</div>
						</div>
					</div>

					<!-- ---------- SCHEDULE : fleet ---------- -->
					<div ng-if="tab === 'schedule' && isFleet()">
						<div class="cd-card cd-pad">
							<div class="cd-h">Next port calls &middot; 7 days</div>
							<div class="cd-sub" ng-if="!d.upcoming.length">No port calls planned in the next 7 days.</div>
							<table class="cd-t" ng-if="d.upcoming.length">
								<colgroup><col class="w20"><col class="w26"><col class="w24"><col class="w14"><col class="w16"></colgroup>
								<thead><tr><th>ETA (plan)</th><th>Vessel</th><th>Port</th><th class="n">Planned stay</th><th class="n">To discharge</th></tr></thead>
								<tbody>
									<tr ng-repeat="u in d.upcoming" ng-click="select(u.vesselCode)" class="cd-click">
										<td>{{u.eta}}</td>
										<td>{{u.vesselName}}</td>
										<td><span class="cd-strong">{{u.portCode}}</span> <span class="cd-sub">{{u.portName}}</span></td>
										<td class="n">{{u.stay || '\u2013'}}</td>
										<td class="n">{{u.discharge | number:0}}</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>

				</div>
			</div>
		</div>
	</div>
</div>
