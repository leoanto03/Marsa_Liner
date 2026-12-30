<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<style>
.normal {
	color: blue;
}

.closed {
	color: green;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="LoadingIndicator" style="display: none;">
			<div id="loading-bar-spinner">
				<div class="cg-busy-default-sign">
					<div class="cg-busy-default-spinner">
						<div class="bar1"></div>
						<div class="bar2"></div>
						<div class="bar3"></div>
						<div class="bar4"></div>
						<div class="bar5"></div>
						<div class="bar6"></div>
						<div class="bar7"></div>
						<div class="bar8"></div>
						<div class="bar9"></div>
						<div class="bar10"></div>
						<div class="bar11"></div>
						<div class="bar12"></div>
					</div>
					<div class="cg-busy-default-text ng-binding">Loading...</div>
				</div>
			</div>
		</div>
		<div class="panel-body">
			<div
				class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid"
				id="weekPerformances" name="weekPerformances">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" style="width: 100%;">
					<thead>
						<input type="hidden" id="userId" value="${user.userId}">
						<input type="hidden" id="department"
							value="${user.departmentName}">
						<tr>
							<th ng-if="isDatewise" colspan="17" class="text-center">WEEKLY
								PERFORMANCE REPORT WEEK-{{weeklyPerformanceReport.week}}</th>
							<th
								ng-if="!isDatewise && (FinanceSaveButton || OpsSaveButton||FinalSaveButton)"
								colspan="17" class="text-center">WEEKLY PERFORMANCE REPORT
								WEEK-{{weeklyPerformanceReport.week}}</th>
						</tr>
						<tr>
							<th ng-if="isDatewise" colspan="17" class="text-center">Voyages
								Completed between {{weeklyPerformanceReport.fromDate}} to
								{{weeklyPerformanceReport.toDate}}</th>
							<th ng-if="!isDatewise " colspan="17" class="text-center">Voyages
								Completed between {{weeklyPerformanceReport.fromDate}} to
								{{weeklyPerformanceReport.toDate}}</th>
						</tr>
						<tr ng-if="weeklyPerformanceReport.sector">
							<th colspan="17" class="text-center">Service:
								{{weeklyPerformanceReport.sector}}</th>
						</tr>
						<tr role="row">
							<th rowspan=2 class="text-center">SECTOR</th>
							<th rowspan=2 class="text-center">VESSEL</th>
							<th rowspan=2 class="text-center">VOYAGE</th>
							<!-- IMR cycle from the MOS Budget upload, shown as on the MIS report: the cycle
							     for the mother and each feeder voyage, the feeders under the mother voyage -->
							<th rowspan=2 class="text-center">CYCLE</th>
							<th rowspan=2 class="text-center">PORT ROTATION</th>
							<!-- 							<th rowspan=2 class="text-center">EB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">WB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">NB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">SB %</th> -->
							<!-- 							<th ng-if="wpUserId!='E180' && wpUserId!='E402'" rowspan=2 -->
							<!-- 								class="text-center">Utilization</th> -->
							<th colspan=2 class="text-center">R/V DAYS</th>
							<th rowspan=2 class="text-center">TEU</th>
							<!-- REVENUE and COST are hidden: they show the same figures as Total Revenue and
							     Total Cost, which now carry the drill-down links.
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">REVENUE</th>
							<th rowspan=2 class="text-center">COST</th> -->
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Total Revenue</th>
							<!-- COST split from the same GL postings, so the four add back to Total Cost.
							     Charter, Bunker and Port Cost open their detail in a popup. The four sit under
							     one COST heading, as Proforma / Performed do under R/V DAYS. -->
							<th colspan=4 class="text-center">COST</th>
							<!-- <th rowspan=2 class="text-center">ThirdParty</th>
	           <th rowspan=2 class="text-center">Company</th> -->
<!-- 							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Provision Revenue</th> -->
<!-- 							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Provision Cost</th> -->
							<th rowspan=2 class="text-center">Total Cost</th>
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">P&L</th>
							<!-- Same two figures as the Weekly Performance export: the average quantity on
							     board over the laden legs, against the vessel's TEU capacity and deadweight. -->
							<th colspan=2 class="text-center">UTILIZATION</th>
<!-- 							<th ng-if="!isDatewise" rowspan=2 class="text-center">Remarks</th> -->
						</tr>

						<tr>
							<th class="text-center">Proforma</th>
							<th class="text-center">Performed</th>
							<th class="text-center">CHARTER</th>
							<th class="text-center">BUNKER</th>
							<th class="text-center">EWRI</th>
							<th class="text-center">PORT COST</th>
							<th class="text-center">TEU %</th>
							<th class="text-center">Tonnage %</th>
						</tr>
					</thead>
					<!-- ng-init="setTotals(weekPerformance,$index)" -->
					<tbody ng-repeat="weekPerformance in rowCollection"
						ng-controller="wprchangeCtrl">
						<!-- 						<tr -->
						<!-- 							ng-if="rowCollection[$index].companyCode != rowCollection[$index-1].companyCode && $index!=0"> -->
						<!-- 							<td colspan="4" align="right" class="wpr-text-bold">Total</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalProformaList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPerformedList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalTeusList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalRevenueList[$index]|currency:"$":0 -->
						<!-- 								}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalCostList[$index]|currency:"$":0 -->
						<!-- 								}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPlList[$index]| -->
						<!-- 								currency:"$":0}}</td> -->

						<!-- 						</tr> -->
						<!-- 						<tr -->
						<!-- 							ng-if="rowCollection[$index].companyCode != rowCollection[$index-1].companyCode"> -->
						<!-- 							<td ng-if="isDatewise" colspan=18 align="center" class="bold">{{weekPerformance.companyName}}</td> -->
						<!-- 							<td ng-if="!isDatewise " colspan=19 align="center" class="bold">{{weekPerformance.companyName}}</td> -->
						<!-- 						</tr> -->
						<tr ng-if="$index == 0">
							<td ng-if="isDatewise" colspan=18 align="center" class="bold">{{weekPerformance.companyName}}</td>
							<td ng-if="!isDatewise " colspan=19 align="center" class="bold">{{weekPerformance.companyName}}</td>
						</tr>

						<tr ng-if="rowCollection!=null && rowCollection.length>0"
							data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							<td><span
								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'"
								class="tool-tip-span"
								ng-if="rowCollection[$index].SECTOR_ID != rowCollection[$index-1].SECTOR_ID">{{weekPerformance.SECTOR_ID}}</span>
							</td>
							<a id="newRevCostExcelExport" stype="display:none"
								href="filePath/WeeklyPerformaceReport.xls"
								download="WeeklyPerfomaceReport.xls"></a>
							<td><a href="javascript:void(0)" style="color: blue;"
								ng-click="exportExcelWPR(weekPerformance.VOYAGE_ID)"> <span
									class="tool-tip-span"
									data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.vesselName}}</span>
							</a></td>
							<td class="width_9"><span class="tool-tip-span "><a
									href="javascript:void(0)" style="color: blue;"
									ng-click="exportVoyageCosting(weekPerformance.VOYAGE_ID)">{{weekPerformance.VOYAGE_ID}}</a></span>
							</td>
							<td class="text-center"><span class="wpr-cycle"
								ng-if="weekPerformance.cycle.cycle">{{weekPerformance.cycle.cycle}}</span>
								<span class="wpr-cycle-combined"
								ng-if="weekPerformance.cycle.combinedVoyages"
								title="Feeder voyages pooled into this cycle in the MOS Budget">+
									{{weekPerformance.cycle.combinedVoyages}}</span> <span
								ng-if="!weekPerformance.cycle.cycle" class="text-muted">{{cycleLoaded
									? '-' : '...'}}</span></td>
							<td class="width_30"><span class="tool-tip-span"
								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.PORT_ROTATION}}</span>
							</td>
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.ebPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.wbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.nbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.sbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402'" align="right"><span -->
							<!-- 								class="tool-tip-span">{{weekPerformance.utilization}}</span></td> -->
							<td align="right"><span class="tool-tip-span"
								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.PROFORMA}}</span>
							</td>
							<td align="right"><span class="tool-tip-span"
								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.PERFORMED}}</span>
							</td>
							<td align="right"><span class="tool-tip-span "><a
									ng-href="{{url}}" target="_blank" style="color: blue;"
									ng-click="viewTeus(weekPerformance)">{{weekPerformance.TEUS}}</a></span>
							</td>
							<!-- REVENUE / COST hidden; their links moved to Total Revenue / Total Cost.
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewRevenue(weekPerformance.VOYAGE_ID)">{{weekPerformance.Revenue
										| currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance.currRevenue | currency:"$":0 }}</span></td>
							<td align="right"><span class="tool-tip-span "><a
									ng-href="{{url}}" target="_blank" style="color: blue;"
									ng-click="viewCost(weekPerformance.VOYAGE_ID)">{{weekPerformance.cost|
										currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance.currCost| currency:"$":0 }}</span></td> -->
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewRevenue(weekPerformance.VOYAGE_ID)">{{weekPerformance.totalRevenue
										| currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance.currRevenue | currency:"$":0 }}</span></td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance,'CHARTER')"
								ng-click="viewCostHead(weekPerformance,'CHARTER')">{{costPart(weekPerformance,'CHARTER')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance,'CHARTER')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance,'BUNKER')"
								ng-click="viewCostHead(weekPerformance,'BUNKER')">{{costPart(weekPerformance,'BUNKER')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance,'BUNKER')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="costPart(weekPerformance,'EWRI')">{{costPart(weekPerformance,'EWRI')|
									currency:"$":0 }}</span> <span
								ng-if="!costPart(weekPerformance,'EWRI')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance,'PORT')"
								ng-click="viewCostHead(weekPerformance,'PORT')">{{costPart(weekPerformance,'PORT')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance,'PORT')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402'" align="right"><span class="tool-tip-span">{{weekPerformance.provisionalRevenue| -->
							<!-- 									currency:"$":0 }}</span></td> -->
<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance.provisionalRevenue"
								name="provRev{{$index}}" id="provRevId{{$index}}" />
							</td> -->
<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance.provisionalCost"
								name="provCost{{$index}}" id="provCostId{{$index}}" />
							</td> -->
							<td align="right"><span class="tool-tip-span "><a
									ng-href="{{url}}" target="_blank" style="color: blue;"
									ng-click="viewCost(weekPerformance.VOYAGE_ID)">{{weekPerformance.totalCost|
										currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance.currCost| currency:"$":0 }}</span></td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span"
								ng-class="{'wpr-pl-profit': weekPerformance.profitLoss > 0, 'wpr-pl-loss': weekPerformance.profitLoss < 0}">{{weekPerformance.profitLoss|
									currency:"$":0 }}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="utilizationPart(weekPerformance,'TEU') != null">{{utilizationPart(weekPerformance,'TEU')
									| number:1}}%</span> <span
								ng-if="utilizationPart(weekPerformance,'TEU') == null" class="text-muted">{{utilizationLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="utilizationPart(weekPerformance,'TON') != null">{{utilizationPart(weekPerformance,'TON')
									| number:1}}%</span> <span
								ng-if="utilizationPart(weekPerformance,'TON') == null" class="text-muted">{{utilizationLoaded
									? '-' : '...'}}</span></td>
<!-- 							<td align="right"><textarea rows="2" cols="35"
									class="form-control text-left"
									ng-model="weekPerformance.reviewRemarks"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
<!-- 							<td align="right" ng-if="OpsSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance.reviewRemarksOps"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
<!-- 							<td align="right" ng-if="FinalSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance.reviewRemarksFinal"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
							<!-- <td align="right"> 
	                    <span class="tool-tip-span">{{weekPerformance.THIRD_PARTY}}</span>
	            </td>
	            <td align="right"> 
	                    <span class="tool-tip-span" ng-if="rowCollection[$index].companyCode != rowCollection[$index-1].companyCode" >{{weekPerformance.companyCode}}</span>
	            </td> -->
						</tr>
					</tbody>
					<tbody ng-if="rowCollection1!=null && rowCollection1.length>0"
						ng-repeat="weekPerformance1 in rowCollection1"
						ng-controller="wprchangeTPCtrl">
						<!-- 						<tr -->
						<!-- 							ng-if="rowCollection1[$index].companyCode != rowCollection1[$index-1].companyCode && $index!=0"> -->
						<!-- 							<td colspan="4" align="right" class="wpr-text-bold">Total</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalProformaList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPerformedList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalTeusList[$index]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalRevenueList[$index]|currency:"$":0 -->
						<!-- 								}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalCostList[$index]|currency:"$":0 -->
						<!-- 								}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPlList[$index]| -->
						<!-- 								currency:"$":0}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPCList[$index]| -->
						<!-- 								currency:"$":0}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalTCList[$index]| -->
						<!-- 								currency:"$":0}}</td> -->
						<!-- 						</tr> -->
						<tr
							ng-if="rowCollection1[$index].companyCode != rowCollection1[$index-1].companyCode">
							<td colspan=17 align="center" class="bold">
								<!-- {{weekPerformance1.companyName}} -->
							</td>
						</tr>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-if="$index==0">
							<td colspan=17 align="center" class="bold">Marsa Ocean -
								Third Party</td>
						</tr>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							<td><span class="tool-tip-span"
								ng-if="rowCollection1[$index].SECTOR_ID != rowCollection1[$index-1].SECTOR_ID">{{weekPerformance1.SECTOR_ID}}</span>
							</td>
							<td><span class="tool-tip-span ">{{weekPerformance1.vesselName}}</span>
							</td>
							<td class="width_9"><span class="tool-tip-span ">{{weekPerformance1.VOYAGE_ID}}</span>
							</td>
							<td class="text-center"><span class="wpr-cycle"
								ng-if="weekPerformance1.cycle.cycle">{{weekPerformance1.cycle.cycle}}</span>
								<span class="wpr-cycle-combined"
								ng-if="weekPerformance1.cycle.combinedVoyages"
								title="Feeder voyages pooled into this cycle in the MOS Budget">+
									{{weekPerformance1.cycle.combinedVoyages}}</span> <span
								ng-if="!weekPerformance1.cycle.cycle" class="text-muted">{{cycleLoaded
									? '-' : '...'}}</span></td>
							<td class="width_30"><span class="tool-tip-span">{{weekPerformance1.PORT_ROTATION}}</span>
							</td>
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.ebPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.wbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.nbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td class="width_30"><span class="tool-tip-span" -->
							<!-- 								data-ng-class="weekPerformance.completionFlag == 'C'? 'closed' : 'normal'">{{weekPerformance.sbPer}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402'" align="right"><span -->
							<!-- 								class="tool-tip-span">{{weekPerformance.utilization}}</span></td> -->
							<td align="right"><span class="tool-tip-span">{{weekPerformance1.PROFORMA}}</span>
							</td>
							<td align="right"><span class="tool-tip-span">{{weekPerformance1.PERFORMED}}</span>
							</td>
							<td align="right">
								<!--              <span class="tool-tip-span "><a href="javascript:void(0)" style="color:blue;" ng-click="exportTeus(weekPerformance)">{{weekPerformance1.TEUS}}</a></span> -->
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewTeus(weekPerformance1)">{{weekPerformance1.TEUS}}</a></span>
								<!-- <span class="tool-tip-span">{{weekPerformance.TEUS}}</span> -->
							</td>
							<!-- REVENUE / COST hidden; their links moved to Total Revenue / Total Cost.
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewRevenue(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.Revenue
										| currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> /
									{{weekPerformance1.currRevenue | currency:"$":0 }}</span>
							</td>
							<td align="right">
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewCost(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.cost|
										currency:"$":0}} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance1.currCost| currency:"$":0 }}</span>
							</td> -->
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewRevenue(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.totalRevenue
										| currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> /
									{{weekPerformance1.currRevenue | currency:"$":0 }}</span>
							</td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance1,'CHARTER')"
								ng-click="viewCostHead(weekPerformance1,'CHARTER')">{{costPart(weekPerformance1,'CHARTER')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance1,'CHARTER')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance1,'BUNKER')"
								ng-click="viewCostHead(weekPerformance1,'BUNKER')">{{costPart(weekPerformance1,'BUNKER')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance1,'BUNKER')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="costPart(weekPerformance1,'EWRI')">{{costPart(weekPerformance1,'EWRI')|
									currency:"$":0 }}</span> <span
								ng-if="!costPart(weekPerformance1,'EWRI')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><a href="javascript:void(0)"
								style="color: blue;"
								ng-if="costPart(weekPerformance1,'PORT')"
								ng-click="viewCostHead(weekPerformance1,'PORT')">{{costPart(weekPerformance1,'PORT')|
									currency:"$":0 }}</a> <span
								ng-if="!costPart(weekPerformance1,'PORT')" class="text-muted">{{costSplitLoaded
									? '-' : '...'}}</span></td>
<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance1.provisionalRevenue"
								name="provRevtp{{$index}}" id="provRevtpId{{$index}}" />
							</td> -->
<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance1.provisionalCost"
								name="provCosttp{{$index}}" id="provCosttpId{{$index}}" />
							</td> -->
							<td align="right">
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewCost(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.totalCost|
										currency:"$":0}} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance1.currCost| currency:"$":0 }}</span>
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span"
								ng-class="{'wpr-pl-profit': weekPerformance1.profitLoss > 0, 'wpr-pl-loss': weekPerformance1.profitLoss < 0}">{{weekPerformance1.profitLoss|
									currency:"$":0 }}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="utilizationPart(weekPerformance1,'TEU') != null">{{utilizationPart(weekPerformance1,'TEU')
									| number:1}}%</span> <span
								ng-if="utilizationPart(weekPerformance1,'TEU') == null" class="text-muted">{{utilizationLoaded
									? '-' : '...'}}</span></td>
							<td align="right"><span class="tool-tip-span"
								ng-if="utilizationPart(weekPerformance1,'TON') != null">{{utilizationPart(weekPerformance1,'TON')
									| number:1}}%</span> <span
								ng-if="utilizationPart(weekPerformance1,'TON') == null" class="text-muted">{{utilizationLoaded
									? '-' : '...'}}</span></td>
<!-- 							<td align="right"><textarea rows="2" cols="35"
									class="form-control text-left"
									ng-model="weekPerformance1.reviewRemarks"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
<!-- 							<td align="right" ng-if="OpsSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance1.reviewRemarksOps"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
<!-- 							<td align="right" ng-if="FinalSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance1.reviewRemarksFinal"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->

						</tr>
					</tbody>
					<tbody>
						<!-- 						<tr> -->
						<!-- 							<td colspan="4" align="right" class="wpr-text-bold">Total</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalProformaList[resultLength]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPerformedList[resultLength]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalTeusList[resultLength]}}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalRevenueList[resultLength]| -->
						<!-- 								currency:"$":0 }}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalCostList[resultLength]| -->
						<!-- 								currency:"$":0 }}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPlList[resultLength]| -->
						<!-- 								currency:"$":0 }}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalPCList[resultLength]| -->
						<!-- 								currency:"$":0 }}</td> -->
						<!-- 							<td align="right" class="wpr-text-bold">{{totalTCList[resultLength]| -->
						<!-- 								currency:"$":0 }}</td> -->
						<!-- 						</tr> -->
						<tr>
							<td colspan="5" align="right" class="wpr-text-bold">Grand
								Total</td>
							<td align="right" class="wpr-text-bold">{{gTotalProforma}}</td>
							<td align="right" class="wpr-text-bold">{{gTotalPerformed}}</td>
							<td align="right" class="wpr-text-bold">{{gTotalTeus}}</td>
							<!-- REVENUE / COST totals hidden with their columns.
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalRevenue| currency:"$":0 }}<span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> / {{gTotalCR |
									currency:"$":0 }}</span></td>
							<td align="right" class="wpr-text-bold">{{gTotalCost|
								currency:"$":0 }}<span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> / {{gTotalCC |
									currency:"$":0 }}</span>
							</td> -->
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalTR| currency:"$":0 }}<span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> / {{gTotalCR |
									currency:"$":0 }}</span></td>
							<td align="right" class="wpr-text-bold">{{costPartTotal('CHARTER')|
								currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold">{{costPartTotal('BUNKER')|
								currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold">{{costPartTotal('EWRI')|
								currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold">{{costPartTotal('PORT')|
								currency:"$":0 }}</td>
<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalPR| currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold"></td> -->
							<td align="right" class="wpr-text-bold">{{gTotalTC|
								currency:"$":0 }}<span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> / {{gTotalCC |
									currency:"$":0 }}</span></td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold"
								ng-class="{'wpr-pl-profit': gTotalPl > 0, 'wpr-pl-loss': gTotalPl < 0}">{{gTotalPl|
								currency:"$":0 }}</td>
							<!-- Utilization is a per-voyage percentage; totalling it would mean nothing. -->
							<td align="right" class="wpr-text-bold"></td>
							<td align="right" class="wpr-text-bold"></td>
						</tr>

					</tbody>
				</table>
			</div>
		</div>
		<div id="sample"></div>
		<div class="form-actions">
			<div class="row">
				<a id="voyCostXLExport" stype="display:none" href={{filePath}}
					download={{fileName}}></a> <a id="wprExcelExport"
					stype="display:none" href={{wprFilePath}} download={{wprFileName}}></a>
				<a id="revExcelExport" stype="display:none" href={{revFilePath}}
					download={{revFileName}}></a> <a id="costExcelExport"
					stype="display:none" href={{costFilePath}}
					download={{costFileName}}></a> <a id="teusExcelExport"
					stype="display:none" href={{teusFilePath}}
					download={{teusFileName}}></a>
				<div class="col-md-12" id="divLikId">
					<!-- 					<button class="btn btn-primary" type="button" id="reviewId" -->
					<!-- 						ng-click="enableDisableReview()" ng-if="!isReview">Enable Review</button> -->

					<button class="btn btn-primary" type="button" id="reviewId"
						ng-click="saveReview('Finance')" ng-if="FinanceSaveButton">Finance
						Review</button>
					<button class="btn btn-primary" type="button" id="reviewId2"
						ng-click="saveReview('OPS')" ng-if="OpsSaveButton">Ops
						Review</button>
					<button class="btn btn-primary" type="button" id="reviewId3"
						ng-click="saveReview('Final')" ng-if="FinalSaveButton">Final
						Review</button>

					<!-- 					<button class="btn btn-danger" type="button" id="reviewCancelId" -->
					<!-- 						ng-click="enableDisableReview()" ng-if="isReview">Cancel Review</button> -->
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport()">Export Excel</button>
	<!-- 					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReportopr() " ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E1060'" style="background-color: #ffb7c5;border-color: #00cdc9;">Export Excel(Operations)</button> -->
<!-- 					<button class="btn btn-success" type="submit" id="exportPdf"
						ng-click="pdfReport()">
						<i class="fa fa-save"></i> Export Pdf
					</button>
					<button class="btn btn-success" type="submit" id="exportPdf"
						ng-click="pdfConsolidatedReport()">
						<i class="fa fa-save"></i> Export Consolidated Pdf
					</button> -->

<!-- 					<button class="btn btn-success" type="submit" id="exportXls"
						ng-click="excelConsolidatedReport()">
						<i class="fa fa-save"></i> Consolidated Export Excel
					</button> 
					<button class="btn btn-success" type="submit" id="exportXls"
						ng-click="excelConsolidatedReportopr()" ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E1060'" style="background-color: #ffb7c5;border-color: #00cdc9;">
						<i class="fa fa-save"></i> Consolidated Export Excel(Operations)
					</button>  -->
<!-- 					<button
						nf-if="!(FinanceSaveButton==false && OpsSaveButton==false && FinalSaveButton==false)"
						class="btn btn-success" type="submit" id="refresh"
						ng-click="refreshReport()">
						<i class="fa fa-save"></i> Refresh
					</button> -->
					<button class="btn btn-danger" type="submit" ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
		<div class="col-md-12">
			<div class="col-md-6"
				style="font-size: 14px; padding: 0; color: red;">
				<span ng-if="reviewMessage!=null && reviewMessage!='' ">*{{reviewMessage}}</span><br>
				<!-- Current-value note intentionally removed. -->
			</div>
		</div>

	</div>
</div>
<!-- Charter / Bunker / Port Cost detail. Management view: vessel, voyage, description, amount. -->
<script type="text/ng-template" id="wprCostHeadModal">
<div class="wpr-cost-head">
	{{costHeadTitle}} &mdash; {{costHeadVoyage.vesselName}} {{costHeadVoyage.VOYAGE_ID}}
</div>
<div class="wpr-cost-body">
	<!-- Bunker: average cost per voyage day - the Bunker figure over the voyage's performed days -->
	<div class="wpr-cost-split wpr-cost-split-top" ng-if="costHeadPart == 'BUNKER' && bunkerPerDay != null">
		<div class="wpr-cost-split-row per-day">
			<span class="calc">Average bunker cost per day:
				&#36;{{bunkerColumn | number:2}} &divide; {{bunkerVoyageDays | number:2}} voyage days</span>
			<span class="amt">{{bunkerPerDay | number:2}}</span>
		</div>
	</div>
	<!-- Port Cost: PIN-wise lines with the port call each belongs to, sub-totalled per port call -->
	<div ng-if="costHeadPart == 'PORT'">
		<div ng-if="costHeadLoading" class="wpr-cost-empty">Loading&hellip;</div>
		<div ng-if="!costHeadLoading && portCostRows.length == 0" class="wpr-cost-empty">Nothing posted for this voyage.</div>
		<table class="table table-condensed wpr-cost-table"
			ng-if="!costHeadLoading && portCostRows.length > 0">
			<thead>
				<tr>
					<th>PIN / Doc No</th>
					<th>Port</th>
					<th>Account Head</th>
					<th class="text-right">USD</th>
				</tr>
			</thead>
			<tbody>
				<tr ng-repeat="portRow in portCostRows" ng-class="{'wpr-port-subtotal': portRow.subtotal}">
					<td ng-if="!portRow.subtotal">{{portRow.docNo}}</td>
					<td ng-if="!portRow.subtotal">{{portRow.portLabel}}</td>
					<td ng-if="!portRow.subtotal">{{portRow.head}}</td>
					<td ng-if="portRow.subtotal" colspan="3" class="text-right">{{portRow.label}} total</td>
					<td class="text-right">{{portRow.amount | number:2}}</td>
				</tr>
			</tbody>
			<tfoot>
				<tr>
					<td colspan="3" class="text-right">Total</td>
					<td class="text-right">{{portCostTotal | number:2}}</td>
				</tr>
			</tfoot>
		</table>
		<div class="wpr-cost-split-note alert-diff"
			ng-if="!costHeadLoading && (portCostColumn - portCostTotal > 1 || portCostTotal - portCostColumn > 1)">
			The Port Cost column shows {{portCostColumn | number:2}}, which is {{portCostColumn - portCostTotal | number:2}}
			away from these postings &mdash; the voyage&rsquo;s Total Cost on the report differs from its GL postings.
		</div>
	</div>
	<!-- Bunker: how the figure is worked out comes first; the posting lines follow below it -->
	<div class="wpr-cost-split wpr-cost-split-top" ng-if="bunkerSplitGroups.length > 0">
		<div class="wpr-cost-split-head">How the bunker cost is worked out</div>
		<div ng-repeat="g in bunkerSplitGroups">
			<div class="wpr-cost-split-row" ng-repeat="b in g.lines">
				<span class="calc">{{b.port || 'Whole voyage'}} &middot; {{b.fuel}}
					<span ng-if="b.qty != null">{{b.qty | number:2}} MT &times; &#36;{{b.rate | number:2}}/MT</span>
					<span ng-if="b.qty == null" class="wpr-cost-split-muted">no quantity on record</span></span>
				<span class="amt">{{b.amount | number:2}}</span>
			</div>
			<div class="wpr-cost-split-row subtotal" ng-if="g.lines.length > 1">
				<span class="calc">{{g.fuel}} &ndash; {{g.qty | number:2}} MT</span>
				<span class="amt">{{g.amount | number:2}}</span>
			</div>
		</div>
		<div class="wpr-cost-split-row total" ng-if="bunkerSplitGroups.length > 1">
			<span class="calc">Total posted</span>
			<span class="amt">{{bunkerSplitAmount | number:2}}</span>
		</div>
		<div class="wpr-cost-split-note"
			ng-if="costHeadRows.length > 0 && (bunkerSplitAmount - costHeadTotal > 1 || costHeadTotal - bunkerSplitAmount > 1)">
			These lines add up to {{bunkerSplitAmount | number:2}} but {{costHeadTotal | number:2}} is posted below &mdash; the rest was not posted through Cost Validation, so it has no quantity behind it.
		</div>
		<div class="wpr-cost-split-check" ng-if="bunkerVoyageList.length > 0">
			<div class="wpr-cost-split-row">
				<span class="calc">Fuel burnt per Voyage Costing:
					<span ng-repeat="v in bunkerVoyageList">{{$first ? '' : ' + '}}{{v.fuel}} {{v.qty | number:2}} MT &times; &#36;{{v.rate | number:2}}</span></span>
				<span class="amt">{{bunkerVoyageAmount | number:2}}</span>
			</div>
			<div class="wpr-cost-split-note alert-diff" ng-if="bunkerSplitAmount - bunkerVoyageAmount > 1">
				Posted is {{bunkerSplitAmount - bunkerVoyageAmount | number:2}} more than the fuel burnt &mdash; check the voyage&rsquo;s bunker postings.
			</div>
			<div class="wpr-cost-split-note alert-diff" ng-if="bunkerVoyageAmount - bunkerSplitAmount > 1">
				Posted is {{bunkerVoyageAmount - bunkerSplitAmount | number:2}} less than the fuel burnt &mdash; check the voyage&rsquo;s bunker postings.
			</div>
		</div>
	</div>
	<div ng-if="costHeadPart != 'PORT' && costHeadLoading" class="wpr-cost-empty">Loading&hellip;</div>
	<div ng-if="costHeadPart != 'PORT' && !costHeadLoading && costHeadRows.length == 0" class="wpr-cost-empty">Nothing posted for this voyage.</div>
	<table class="table table-condensed wpr-cost-table"
		ng-if="costHeadPart != 'PORT' && !costHeadLoading && costHeadRows.length > 0">
		<thead>
			<tr>
				<th>Vessel</th>
				<th>Voyage</th>
				<th>Description</th>
				<th class="text-right">USD</th>
			</tr>
		</thead>
		<tbody>
			<tr ng-repeat="costRow in costHeadRows">
				<td>{{costRow.vessel}}</td>
				<td>{{costRow.voyage}}</td>
				<td>{{costRow.description}}</td>
				<td class="text-right">{{costRow.amount | number:2}}</td>
			</tr>
		</tbody>
		<tfoot>
			<tr>
				<td colspan="3" class="text-right">Total</td>
				<td class="text-right">{{costHeadTotal | number:2}}</td>
			</tr>
		</tfoot>
	</table>
	<div class="wpr-cost-split" ng-if="costHeadSplit.length > 0">
		<div class="wpr-cost-split-head">How the charter hire is worked out</div>
		<div class="wpr-cost-split-row" ng-repeat="p in costHeadSplit">
			<span class="calc">{{p.days | number:2}} days &times; &#36;{{p.rate | number:0}} per day</span>
			<span class="amt">{{p.amount | number:2}}</span>
			<span class="per">{{p.periodFrom}} &ndash; {{p.periodTo}}</span>
		</div>
		<div class="wpr-cost-split-row total" ng-if="costHeadSplit.length > 1">
			<span class="calc">{{costHeadSplitDays | number:2}} days in total</span>
			<span class="amt">{{costHeadSplitAmount | number:2}}</span>
		</div>
		<div class="wpr-cost-split-note"
			ng-if="costHeadRows.length > 0 && (costHeadSplitAmount - costHeadTotal > 1 || costHeadTotal - costHeadSplitAmount > 1)">
			The worked-out figure differs from the amount posted above &mdash; check the vessel&rsquo;s charter hire periods.
		</div>
	</div>
</div>
</script>
