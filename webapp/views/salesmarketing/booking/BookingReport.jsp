<style>
.intiallyHidden{
    display: none;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="bookingReportForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselist" id="vessel"
										property="bookingReport.vessel"></selectivity>


								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="bookingReport.voyage"
										 id="voyage"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="pull-right">
						<div class="row">
							<div class="col-md-12 ">
								<button class="btn btn-success" type="button"
									data-ng-click="getBookingReport()">
									<i class="fa">Report</i>
								</button>
								<button class="btn btn-info" type="button" data-ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>
							</div>
						</div>
					</div>
				</div>
				<div  class="LoadingIndicator" style="display:none;">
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
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
  <!-- <div infinite-scroll='loadMore()' infinite-scroll-distance='2'>
    <img ng-repeat='image in images' ng-src='http://placehold.it/225x250&text={{image}}'>
  </div> -->
  <div class="col-sm-12" data-ng-if="globalBookingReportVw.length > 0">
   <div infinite-scroll='loadMore()' >
   				<div class="padding-top-bottom-2" data-ng-repeat="objBookingRptDtl in bookingReportVw track by $index"> 
				<div class="panel-group">
				<div class="panel panel-default">
				
				<div data-ng-if="bookingReportVw.length > 0">
					<div class="panel-heading bold toggleBlock-currsor" style="background-color: rgba(128, 128, 128, 0.32) !important;" data-ng-click="toggleBlock(objBookingRptDtl.typeName)">{{objBookingRptDtl.typeName}}</div>
					<div id="{{objBookingRptDtl.typeName}}" class="intiallyHidden">
					<div class="widget-body no-padding margin-top-2">
					<table style="width: 100%" align=center data-ng-if="robHeaderList.length > 0">
						<tr>
							<td>
								<table bgcolor=white>
									<tr>
										<td>
											<table cellspacing="0" cellpadding="0" bordercolor="#808080"
												border="1" bgcolor="#ffffff">

												<tbody>
													<tr class="subcolor1">
														<td class="text-center" rowspan=2><span class=bold>ROB
																FROM LASTVOY</span></td>
														<td class="text-center" colspan=2
															style='text-align: center;'
															data-ng-repeat="objPod in robHeaderList"><span
															class="bold padding-spac">{{objPod.port}}</span></td>
													</tr>
													<tr class="subcolor padding-spac">

														<td  class="text-right padding-both-side-5"
															data-ng-repeat-start="objRobFinaltot in objBookingRptDtl.finalRobBookingRpt track by $index">
															<span data-ng-if="objRobFinaltot.teus === null" >0</span>
															<span data-ng-if="objRobFinaltot.teus !== null" >{{objRobFinaltot.teus}}</span>
														</td>
														<td  class="text-right padding-both-side-5" data-ng-repeat-end>
														<span data-ng-if="objRobFinaltot.weight === null" >0.00</span>
														<span data-ng-if="objRobFinaltot.weight !== null">{{objRobFinaltot.weight | number:2}}</span>
														</td>
													</tr>
												</tbody>
											</table>

										</td>

									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>&nbsp;</td>
						</tr>
					</table>
				</div>
				
				<div class="widget-body no-padding margin-top-2">
					<table style="width: 100%" align=center>
						<tr>
							<td>
								<table bgcolor=white>
									<tr>
										<td>
											<table cellspacing="0" cellpadding="0" bordercolor="#808080"
												border="1" bgcolor="#ffffff">

												<tr class="subcolor1">
													<td class="text-center" rowspan=2><span class=bold>ETA</span></td>
													<td class="text-center"><span class=bold>POD</span></td>
													<td class="text-center" colspan=2
														style='text-align: center;'
														data-ng-repeat="objPod in podHeaderList"><span
														class="bold padding-spac">{{objPod.port}}</span></td>
												</tr>
												<tr class="subcolor1">
													<td class="text-center"><span class=bold>POL</span></td>
													<td data-ng-repeat-start="objPod1 in podHeaderList"
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">{{objPod1.total}}</span></td>
													<td data-ng-repeat-end
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">{{objPod1.weight}}</span></td>


												</tr>
												<tbody>
													<tr class="subcolor padding-spac"
														data-ng-repeat="objrowValues in  objBookingRptDtl.lsPolWiseBookingRpt">
														<td class='padding-both-side-5'>{{objrowValues.eta}}</td>
														<td class='text-center'>{{objrowValues.portSeq}}-{{objrowValues.pol}}</td>
														<td class='text-right padding-both-side-5'
															data-ng-repeat-start="totPodDetails in objrowValues.lsPodWiseDtls track by $index">
															<span  data-ng-if="totPodDetails.teus === null">-</span> <span
															 data-ng-if="totPodDetails.teus !== null">{{totPodDetails.teus}}</span>
														</td>
														<td class='text-right padding-both-side-5' data-ng-repeat-end><span data-ng-if="totPodDetails.weight === null">-</span> <span
															data-ng-if="totPodDetails.weight !== null">{{totPodDetails.weight | number:2}}</span></td>
													</tr>
													<tr class="subcolor padding-spac">
														<td></td>
														<td class='text-center'>Total</td>
														<td class="text-right padding-both-side-5"
															data-ng-repeat-start="objFinaltot in objBookingRptDtl.finalTotlPodWiseBooking track by $index">
															<span data-ng-if="objFinaltot.teus === null" >0</span>
															<span data-ng-if="objFinaltot.teus !== null" >{{objFinaltot.teus}}</span>
														</td>
														<td class="text-right padding-both-side-5" data-ng-repeat-end>
														<span  data-ng-if="objFinaltot.weight === null">0.00</span>
														<span data-ng-if="objFinaltot.weight !== null">{{objFinaltot.weight | number:2}}</span>
														</td>
													</tr>

												</tbody>
											</table>

										</td>

									</tr>
								</table>
							</td>
						</tr>
					</table>
				</div>
				<div class="widget-body no-padding margin-top-2">
					<table style="width: 100%" align=center>
						<tr>
							<td>
								<table bgcolor=white>
									<tr>
										<td>
											<table cellspacing="0" cellpadding="0" bordercolor="#808080"
												border="1" bgcolor="#ffffff">

												<tr class="subcolor1">
													<td class="text-center" rowspan=2><span
														class="bold padding-spac">Pol</span></td>
													<td class="text-center" colspan=4
														style='text-align: center;'
														data-ng-repeat="objContHeade in headerTypeConstanst"><span
														class="bold padding-spac">{{objContHeade}}</span></td>
														<td class="text-center" rowspan=2
														><span
														class="bold padding-spac">Avg WGT</span></td>
														<td class="text-center" colspan=3
														><span
														class="bold padding-spac">Total On Board</span></td>
														<td class="text-center" colspan=3
														><span
														class="bold padding-spac">Allocation</span></td>
														<td class="text-center" colspan=3
														><span
														class="bold padding-spac">% Load Factor</span></td>
														<td class="text-center" colspan=3
														><span
														class="bold padding-spac">Excess On Board</span></td>
														
														
												</tr>
												<tr class="subcolor1">
													<td class="text-center padding-both-side-2"><span
														class="bold padding-spac">20's</span></td>
														<td 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">40's</span></td>
														<td 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">45's</span></td>
													<td class="text-center padding-both-side-2"><span
														class="bold padding-spac">Total</span></td>
														<td class="text-center padding-both-side-2"><span
														class="bold padding-spac">20's</span></td>
														<td 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">40's</span></td>
														<td 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">45's</span></td>
													<td class="text-center padding-both-side-2"><span
														class="bold padding-spac">Total</span></td>
														<td class="text-center padding-both-side-2"><span
														class="bold padding-spac">20's</span></td>
														<td 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">40's</span></td>
													<td class="text-center padding-both-side-2" colspan=2><span
														class="bold padding-spac">OOG killed</span></td>
													<td  data-ng-repeat="column in headerConstanst  track by $index" 
														class="text-center padding-both-side-2"><span
														class="bold padding-spac">{{column}}</span></td>
													</tr>
												<tbody>
													 <tr class="subcolor padding-spac"
														data-ng-repeat="objValues in  objBookingRptDtl.lsPolContainerWiseDtls">
														<td class='text-center'>{{objValues.portSeq}}-{{objValues.pol}}</td>
														<td data-ng-repeat-start="totContDetails in objValues.lsContWiseDtls track by $index" class="text-right padding-both-side-5">
															<span  >{{totContDetails.twenty}}</span>
														</td>
														<td class="text-right padding-both-side-5"><span>{{totContDetails.forty}}</span></td>
														<td  class="text-right padding-both-side-5"><span  >{{totContDetails.fortyfive}}</span></td>
														<td class="text-right padding-both-side-5" data-ng-if="totContDetails.columnName='OOG' ? colspan=2 : colspan=1" data-ng-repeat-end> <span  >{{totContDetails.total}}</span></td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.avgWgt === null">0</span>
														 <span  data-ng-if="objValues.avgWgt !== null">{{objValues.avgWgt | number : 2}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.teus === null">0</span>
														 <span  data-ng-if="objValues.teus !== null">{{objValues.teus}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.weight === null">0</span>
														 <span  data-ng-if="objValues.weight !== null">{{objValues.weight | number : 2}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.totMoves === null">0</span>
														 <span  data-ng-if="objValues.totMoves !== null">{{objValues.totMoves}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.allocTeus === null">0</span>
														 <span  data-ng-if="objValues.allocTeus !== null">{{objValues.allocTeus}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.allocWeight === null">0</span>
														 <span  data-ng-if="objValues.allocWeight !== null">{{objValues.allocWeight}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span  data-ng-if="objValues.allocTotMoves === null">0</span>
														 <span  data-ng-if="objValues.allocTotMoves !== null">{{objValues.allocTotMoves}}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span data-ng-if="objValues.allocTeus === 0 || objValues.allocTeus === null">0</span><span data-ng-if="objValues.allocTeus !== 0">{{objValues.teus / objValues.allocTeus | percentage }}</span>
														</td>
														<td class="text-right padding-both-side-5"> <span data-ng-if="objValues.allocWeight === 0 || objValues.allocWeight === null">0</span><span data-ng-if="objValues.allocWeight !== 0">{{objValues.weight / objValues.allocWeight | percentage }}</span>
														</td>
														<td class="text-right padding-both-side-5"><span data-ng-if="objValues.allocTotMoves === 0 || objValues.allocTotMoves === null">0</span><span data-ng-if="objValues.allocTotMoves !== 0">{{objValues.totMoves / objValues.allocTotMoves | percentage }}</span> 
														</td>
														<td class="text-right padding-both-side-5"> {{objValues.teus - objValues.allocTeus}}
														</td>
														<td class="text-right padding-both-side-5"> {{objValues.weight - objValues.allocWeight}}
														</td>
														<td class="text-right padding-both-side-5"> {{objValues.totMoves - objValues.allocTotMoves}}
														</td>
													</tr>
												</tbody>
											</table>

										</td>

									</tr>
								</table>
							</td>
						</tr>
					</table>
				</div>
				</div>
				</div>
				</div>
				</div>
	</div>
	<div data-ng-show='bookingReport.loadBusy'>Loading data...</div>
	</div>
	</div>
			</form>
		</div>
	</div>
</div>
