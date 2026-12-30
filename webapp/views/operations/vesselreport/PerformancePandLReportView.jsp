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
		<div class="col-md-12">
			<div class="col-md-9"
				style="font-size: 14px; padding: 0; color: red;"><b>NOTE:</b><br>
				<span ng-if="reviewMessage!=null && reviewMessage!='' ">*{{reviewMessage}}</span><br ng-if="reviewMessage!=null && reviewMessage!='' ">
				<span style="color: Black">1)</span><span style="color: Blue"> The voyage must be </span><span style="color: red"> <b>closed.</b></span><br>
				<span style="color: Black">2)</span><span style="color: Blue"> The voyage must have at least </span><span style="color: red"> <b> the first Arrival Report completed</b></span>, <span style="color: Blue">and </span><span style="color: red"> <b>a Next Voyage </b></span> <span style="color: Blue">must be marked in the Voyage Plan.</span><br>
				<span style="color: Black">3)</span><span style="color: Blue"> Amount specified in <span style="color: red"><b>Red</b></span> are current values after reviewed.</span><br>
				<span style="color: Black">4)</span><span style="color: Blue"> Please note that when <span style="color: red"><b>no actual cost transaction</b></span> is available, the system will display the corresponding cost amount from the <span style="color: red"><b>RVC</b></span> instead.</span><br>
				<span style="color: Black">5)</span><span style="color: Blue"> The <span style="color: red"><b>Info</b></span> icon provided against each cost value displays the detailed breakup of the cost amounts retrieved from the <span style="color: red"><b>RVC</b></span>.
				</span><br>
			</div>
		</div>
		<br><br><br><br><br>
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
							<th ng-if="isDatewise" colspan="18" class="text-center">PERFORMANCE P&L REPORT WEEK-{{weeklyPerformanceReport.week}}</th>
							<th
								ng-if="!isDatewise && (FinanceSaveButton || OpsSaveButton||FinalSaveButton)"
								colspan="14" class="text-center">PERFORMANCE P&L REPORT
								WEEK-{{weeklyPerformanceReport.week}}</th>
						</tr>
						<tr>
							<th ng-if="isDatewise" colspan="20" class="text-center">Voyages
								Completed between {{weeklyPerformanceReport.fromDate}} to
								{{weeklyPerformanceReport.toDate}}</th>
							<th ng-if="!isDatewise " colspan="20" class="text-center">Voyages
								Completed between {{weeklyPerformanceReport.fromDate}} to
								{{weeklyPerformanceReport.toDate}}</th>
						</tr>
						<tr role="row">
							<th rowspan=2 class="text-center">SECTOR</th>
							<th rowspan=2 class="text-center">VESSEL</th>
							<th rowspan=2 class="text-center">VOYAGE</th>
							<th rowspan=2 class="text-center">PORT ROTATION</th>
							<!-- 							<th rowspan=2 class="text-center">EB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">WB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">NB %</th> -->
							<!-- 							<th rowspan=2 class="text-center">SB %</th> -->
							<!-- 							<th ng-if="wpUserId!='E180' && wpUserId!='E402'" rowspan=2 -->
							<!-- 								class="text-center">Utilization</th> -->
							<th colspan=2 class="text-center">R/V DAYS</th>
							<th rowspan=2 class="text-center">TEU</th>
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">REVENUE</th>
							<th rowspan=2 class="text-center">COST</th>
							<!-- <th rowspan=2 class="text-center">ThirdParty</th>
	           <th rowspan=2 class="text-center">Company</th> -->
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Provision Revenue</th>
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Provision Cost</th>
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">Total Revenue</th>
							<th rowspan=2 class="text-center">Total Cost</th>
							<th ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" rowspan=2
								class="text-center">P&L</th>
							<!-- <th ng-if="!isDatewise" rowspan=2 class="text-center">Remarks</th> -->
						</tr>

						<tr>
							<th class="text-center">Proforma</th>
							<th class="text-center">Performed</th>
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
						<!-- 							<td ng-if="isDatewise" colspan=13 align="center" class="bold">{{weekPerformance.companyName}}</td> -->
						<!-- 							<td ng-if="!isDatewise " colspan=14 align="center" class="bold">{{weekPerformance.companyName}}</td> -->
						<!-- 						</tr> -->
						<tr ng-if="$index == 0">
							<td ng-if="isDatewise" colspan=13 align="center" class="bold">{{weekPerformance.companyName}}</td>
							<td ng-if="!isDatewise " colspan=14 align="center" class="bold">{{weekPerformance.companyName}}</td>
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
								ng-if="weekPerformance.costFromProforma" style="color: red;"
								title="System cost is zero - showing the total actual cost from the voyage cost proforma">*</span>
								<span ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance.currCost| currency:"$":0 }}</span> <a
								href="javascript:void(0)" title="Cost Breakup"
								ng-click="showCostDetail(weekPerformance.VOYAGE_ID)"> <i
									class="fa fa-info-circle"></i></a></td>
							<!-- 							<td ng-if="wpUserId!='E180' && wpUserId!='E402'" align="right"><span class="tool-tip-span">{{weekPerformance.provisionalRevenue| -->
							<!-- 									currency:"$":0 }}</span></td> -->
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance.provisionalRevenue"
								name="provRev{{$index}}" id="provRevId{{$index}}" />
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance.provisionalCost"
								name="provCost{{$index}}" id="provCostId{{$index}}" />
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span">{{weekPerformance.totalRevenue|
									currency:"$":0 }}</span></td>
							<td align="right"><span class="tool-tip-span">{{weekPerformance.totalCost|
									currency:"$":0 }}</span></td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span">{{weekPerformance.profitLoss|
									currency:"$":0 }}</span></td>
							<!-- <td align="right"><textarea rows="2" cols="35"
									class="form-control text-left"
									ng-model="weekPerformance.reviewRemarks"
									name="remarks{{$index}}" style="resize: none"></textarea></td>
							<td align="right" ng-if="OpsSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance.reviewRemarksOps"
									name="remarks{{$index}}" style="resize: none"></textarea></td> -->
							<!-- <td align="right" ng-if="FinalSaveButton"><textarea rows="2"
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
							<td colspan=11 align="center" class="bold">
								<!-- {{weekPerformance1.companyName}} -->
							</td>
						</tr>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-if="$index==0">
							<td colspan=14 align="center" class="bold">Marsa Shipping -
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
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<!--               //<span class="tool-tip-span "><a href="javascript:void(0)" style="color:blue;" ng-click="exportRevenue(weekPerformance.VOYAGE_ID)">{{weekPerformance1.Revenue | currency:"$":0 }}</a></span> -->
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewRevenue(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.Revenue
										| currency:"$":0 }} </a></span> <span
								ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;"> /
									{{weekPerformance1.currRevenue | currency:"$":0 }}</span>
							</td>
							<td align="right">
								<!--              //<span class="tool-tip-span "><a href="javascript:void(0)" style="color:blue;" ng-click="exportCost(weekPerformance.VOYAGE_ID)">{{weekPerformance1.cost| currency:"$":0}}</a></span> -->
								<span class="tool-tip-span "><a ng-href="{{url}}"
									target="_blank" style="color: blue;"
									ng-click="viewCost(weekPerformance1.VOYAGE_ID)">{{weekPerformance1.cost|
										currency:"$":0}} </a></span> <span
								ng-if="weekPerformance1.costFromProforma" style="color: red;"
								title="System cost is zero - showing the total actual cost from the voyage cost proforma">*</span>
								<span ng-if="reviewMessage!=null && reviewMessage!='' "
								class="tool-tip-span" style="color: red;">/
									{{weekPerformance1.currCost| currency:"$":0 }}</span> <a
								href="javascript:void(0)" title="Cost Breakup"
								ng-click="showCostDetail(weekPerformance1.VOYAGE_ID)"> <i
									class="fa fa-info-circle"></i></a>
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance1.provisionalRevenue"
								name="provRevtp{{$index}}" id="provRevtpId{{$index}}" />
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right">
								<input type="text" class="form-control input-sm"
								data-ng-model="weekPerformance1.provisionalCost"
								name="provCosttp{{$index}}" id="provCosttpId{{$index}}" />
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span">{{weekPerformance1.totalRevenue|
									currency:"$":0 }}</span></td>
							<td align="right"><span class="tool-tip-span">{{weekPerformance1.totalCost|
									currency:"$":0 }}</span></td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"><span
								class="tool-tip-span">{{weekPerformance1.profitLoss|
									currency:"$":0 }}</span></td>
							<!-- <td align="right"><textarea rows="2" cols="35"
									class="form-control text-left"
									ng-model="weekPerformance1.reviewRemarks"
									name="remarks{{$index}}" style="resize: none"></textarea></td>
							<td align="right" ng-if="OpsSaveButton"><textarea rows="2"
									cols="35" class="form-control text-left"
									ng-model="weekPerformance1.reviewRemarksOps"
									name="remarks{{$index}}" style="resize: none"></textarea></td>
							<td align="right" ng-if="FinalSaveButton"><textarea rows="2"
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
							<td colspan="4" align="right" class="wpr-text-bold">Grand
								Total</td>
							<td align="right" class="wpr-text-bold">{{gTotalProforma}}</td>
							<td align="right" class="wpr-text-bold">{{gTotalPerformed}}</td>
							<td align="right" class="wpr-text-bold">{{gTotalTeus}}</td>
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
							</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalPR| currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold"></td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalTR| currency:"$":0 }}</td>
							<td align="right" class="wpr-text-bold">{{gTotalTC|
								currency:"$":0 }}</td>
							<td ng-if="wpUserId!='E180' && wpUserId!='E402' && wpUserId!='E1134'" align="right"
								class="wpr-text-bold">{{gTotalPl| currency:"$":0 }}</td>
						</tr>

					</tbody>
				</table>
			</div>
		</div>
		<div id="sample"></div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<a id="wprExcelExport" style="display:none" href="{{prFilePath}}" download="{{prFileName}}"></a>
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport()">Export Excel</button>
					<button class="btn btn-danger" type="submit" ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
	</div>
</div>