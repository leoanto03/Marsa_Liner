<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
/* #bk_summary{height: 57px;} */
.ngdialog-content {
	width: 76% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}

.scrollableContainer {
    height: 500px;
    position: relative;
    padding-top: 35px;
    overflow: hidden;
}

.subcolor {
	background: #42a5f5 !important;
	color: #fff !important;
}

.text_nowrap {
	white-space: nowrap;
}

.custom-color-1 .table-striped>tbody>tr>td, .custom-color-1 .table-striped>tfoot>tr>th
	{
	border: 1px solid #000;
	border-bottom: 1px solid #000;
	color: #1a1a1a;
}

.custom-color-1 .table-striped>thead>tr>th {
	border: 1px solid #000;
	color: #fff;
	border-bottom: 1px solid #000;
	border-left: 1px solid #000;
	border-top: black;
}

.table-bordered>thead>tr>th {
	border: 1px solid #000;
	border-bottom: 1px solid #000;
	color: #1a1a1a;
}

.table-bordered>tbody>tr>th {
	border: 1px solid #000;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 11px;
}
</style>
<script>
    $("#bk_summary").parent().css('padding', '0px 0px 0px 0px');
    $("#bk_summary").parent().css('vertical-align', 'bottom');
    $("#slotheadertd").parent().css('padding', '0px 0px 0px 0px');
</script>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales And Marketing</a></li>
				<li><a x-ui-sref="app.master.vessel">Customer Service
						Department</a></li>
				<li><a x-ui-sref="app.salesmarketing.bookingsummary.search">Booking
						Summary</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="bookingSummaryForm" role="form"
				ng-submit="getbookingSummaryReport(bookingSummaryForm,bookingSummary)"
				novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="vesselList"
										property="bookingSummary.vesselId" id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">POL</label>
								<div class="col-md-7 inputGroupContainer">
									<!-- 	<selectivity  list="polList" property="bookingSummary.polwithSeq" id="polwithSeq"></selectivity> -->

									<select ng-model="bookingSummary.polMultiSelectList"
										multiple="multiple" id="pol" name="pol"
										ng-options="option for option in polList"></select>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Stack</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="stackList" property="bookingSummary.stack"
										id="stack_id"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="voyageList"
										property="bookingSummary.voyageNo" id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">POD</label>
								<div class="col-md-7 inputGroupContainer">
									<!-- <selectivity  list="podList" property="bookingSummary.podwithSeq" id="podwithSeq"></selectivity> -->
									<select ng-model="bookingSummary.podMultiSelectList"
										multiple="multiple" id="pod" name="pod"
										ng-options="option for option in podList"></select>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Sub Slot</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="subSlotList"
										property="bookingSummary.subSlot" id="subSlotId"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Slot
									A/C</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="slotList" property="bookingSummary.slot"
										id="slot_id"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">FPOD</label>
								<div class="col-md-7 inputGroupContainer">
									<select ng-model="bookingSummary.fpodMultiSelectList"
										multiple="multiple" id="fpod" name="fpod"
										ng-options="option.id as option.text for option in fpodList"></select>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-12 col-md-4 col-lg-4 "></div>
					<div class="col-md-12 col-md-4 col-lg-4 ">
						<fieldset>
							<div class="col-md-6"></div>
							<div class="form-group form-group-label-left col-md-6"
								ng-if="robList.length > 0">
								<button class="btn btn-info btn-sm" type="button"
									ng-click="viewRob();">
									<i class="fa "></i> ROB
								</button>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row" ng-if="isRobView">
					<div class=" jarvis-content col-sm-12 col-md-12 col-lg-12">
						<div class="widget-body no-padding ">
							<div style="overflow-x: scroll; overflow-y: hidden;">
								<table id="dt_basic" bordercolor="#808080" border="1"
									bgcolor="#ffffff" cellpadding="20">
									<thead class="dataTables-Main-Head" style="background: orange;">
										<tr>
											<th class="width_7 subTable-brs" style="text-align: center;"
												rowspan="2">MLO</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">STACK</th>
											<th class="width_20 subTable-brs" rowspan="2"
												style="padding: 10px;">POL</th>
											<th class="width_20 subTable-brs" rowspan="2"
												style="padding: 10px;">POD</th>
											<th class="width_7 subTable-brs" rowspan="2"
												style="padding: 10px;">SA</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">SUBSLOT</th>
											<th class="width_10 subTable-brs" rowspan="2" style="padding: 10px;">Book Detail ID</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">M20</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">M40</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">M45</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">D20</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">D40</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">D45</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">R20</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">R40</th>
											<th class="width_5 subTable-brs" style="padding: 10px;">OOG20</th>
											<th class="width_5 subTable-brs" style="padding: 10px;">OOG40</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">RI20</th>
											<th class="width_3 subTable-brs" style="padding: 10px;">RI40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">MH40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">DH40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">RH40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">DI20</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">DI40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">MI20</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">MI40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">FL20</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">FL40</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">51_20</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">51_20</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">TOTAL_TEUS</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">WEIGHT</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">SL</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">REMARKS</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">WO</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">INVOICE_TO</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">IMCHARGE</th>
											<th class="width_10 subTable-brs" rowspan="2"
												style="padding: 10px;">SHIPMENT</th>
										</tr>
									</thead>
									<tbody>
										<tr data-ng-repeat="(trIndex, objLoadingSummary) in robList">
											<td>{{objLoadingSummary.mlo}}</td>
											<td>{{objLoadingSummary.stackCode}}</td>
											<td class="width_20   padding-number-align text-center">{{objLoadingSummary.pol}}</td>
											<td class="width_20   padding-number-align text-center">{{objLoadingSummary.pod}}</td>
											<td class="text-center">{{objLoadingSummary.slotShortName}}</td>
											<td class="text-center">{{objLoadingSummary.subslotShortName}}</td>
											<td class="text-center">{{objLoadingSummary.bookDtlId}}</td>
											<td class="text-center">{{objLoadingSummary.m20}}</td>
											<td class="text-center">{{objLoadingSummary.m40}}</td>
											<td class="text-center">{{objLoadingSummary.m45}}</td>
											<td class="text-center">{{objLoadingSummary.d20}}</td>
											<td class="text-center">{{objLoadingSummary.d40}}</td>
											<td class="text-center">{{objLoadingSummary.d45}}</td>
											<td class="text-center">{{objLoadingSummary.r20}}</td>
											<td class="text-center">{{objLoadingSummary.r40}}</td>
											<td class="text-center">{{objLoadingSummary.oog20}}</td>
											<td class="text-center">{{objLoadingSummary.oog40}}</td>
											<td class="text-center">{{objLoadingSummary.ri20}}</td>
											<td class="text-center">{{objLoadingSummary.ri40}}</td>
											<td class="text-center">{{objLoadingSummary.mh40}}</td>
											<td class="text-center">{{objLoadingSummary.dh40}}</td>
											<td class="text-center">{{objLoadingSummary.rh40}}</td>
											<td class="text-center">{{objLoadingSummary.di20}}</td>
											<td class="text-center">{{objLoadingSummary.di40}}</td>
											<td class="text-center">{{objLoadingSummary.mi20}}</td>
											<td class="text-center">{{objLoadingSummary.mi40}}</td>
											<td class="text-center">{{objLoadingSummary.totTues}}</td>
											<td class="text-center">{{objLoadingSummary.flexi_20}}</td>
											<td class="text-center">{{objLoadingSummary.flexi_40}}</td>
											<td class="text-center">{{objLoadingSummary.im51_20}}</td>
											<td class="text-center">{{objLoadingSummary.im51_40}}</td>
											<td class="text-center">{{objLoadingSummary.weight}}</td>
											<td class="text-center">{{objLoadingSummary.oogsl}}</td>
											<td class="text-center">{{objLoadingSummary.remarks}}</td>
											<td class="text-center">{{objLoadingSummary.wo}}</td>
											<td class="text-center">{{objLoadingSummary.invoiceToShort}}</td>
											<td class="text-center">{{objLoadingSummary.imCharge}}</td>
											<td class="text-center">{{objLoadingSummary.shipment}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<style>

#myDIV {
  width:100%;
  height:45px;
  background-color:#e9dddd;
  border:4px dashed blue;
  border-color: #dc143c;
  text-align: center;
  color: red;
  font-size: 23px;
  font-family: Arial, Helvetica, sans-serif;
   margin-top: 5px;
}
#myDIV1 {
  width:100%;
  height:45px;
  background-color:#27c24c21;
  border:4px dashed blue;
  border-color: green;
  text-align: center;
  color: green;
  font-size: 23px;
  font-family: Arial, Helvetica, sans-serif;
  margin-top: 5px;
  
}
</style>
				<div id="myDIV1"  ng-if="bookingSummary.check=='true'"  >

						<h4>Port Sequence Matching with Booking/Loading</h4>
</div>

<div id="myDIV"  ng-if="bookingSummary.check=='false'"  >

							<h4>Port Sequence Mismatch in Booking/Loading</h4>
</div>
				<div ng-if="messageHeaderList.length > 0">

					<div>
						<header id="btntoggle" data-role="heading"
							class="btn btn-default col-sm-12 col-md-12 col-lg-12"
							data-ng-click="isCollapsed = !isCollapsed">
							<div class="row">
								<a>Report Header</a>
							</div>
						
						<div data-role="content" class="form-horizontal panel"
							data-collapse="isCollapsed">
							<ul class="dragList row list-unstyled">
								<li class="col-md-3 col-sm-3 col-lg-3">
									<div class="row">
										<label class="control-label col-md-8" style="width: 61%">SELECT
											ALL :</label>
										<div class="col-md-4" style="padding-left: 36px;">
											<label class="i-checks m-b-none checkbox"> <input
												type="checkbox" data-ng-click="selectAll(selectall)"
												data-ng-model="selectall" /><i style="margin-left: -12px;"></i>
											</label>
										</div>
									</div>
								</li>
								<li data-ng-repeat="column in messageHeaderList"
									class="col-sm-3 col-md-3 col-lg-3">
									<div class="row" data-ng-drag="column.isDraggable"
										data-ng-drop="column.isDraggable"
										data-ng-drop-success="onDropComplete($index, $data,$event)"
										data-ng-drag-data="column" style="width: 100%">
										<label class="control-label col-md-8">{{column.title}}
											:</label>
										<div class="col-md-4">
											<label class="i-checks m-b-none checkbox"> <input
												type="checkbox" data-ng-click="getSelectedColumn(column)"
												data-ng-model="column.visible"
												data-ng-disabled="column.isDefault" /><i></i>
											</label>
										</div>
									</div>
								</li>
								<li class="col-md-3 col-sm-3 col-lg-3 last-child"
									data-ng-drop="true"
									data-ng-drop-success="onDropComplete($index, $data,$event)">
									<div class="row">
										<div class="col-md-4">
											<label class="i-checks m-b-none checkbox"> </label>
										</div>
									</div>
								</li>
							</ul>
						</div>
					</div> 

					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button class="btn btn-success" type="submit" id="search"
										ng-model="search" ng-click="search();isCollapsed = true;">
										<i class="fa fa-search"></i> Get Summary
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="exportXl" class="btn btn-primary"
										data-ng-click="excel(bookingSummary,summaryReportList);"
										type="button">
										<i class="fa fa-print"></i> Export Excel
									</button>
									<button id="exportXl" class="btn btn-primary"
										data-ng-click="excelWhl(bookingSummary,summaryReportList);"
										type="button" ng-if="userId =='M001' || userId =='E046' || userId =='E752' || userId =='E935'">
										<i class="fa fa-print"></i> WHL Export
									</button>
									<button id="exportXlEVG" class="btn btn-primary"
										data-ng-click="excelEVG(bookingSummary,summaryReportList);"
										type="button" ng-if="userId =='M001' || userId =='E046' || userId =='E585' || userId =='E1057' || userId =='E821' || userId =='E1295' || userId =='E1396' || userId =='E1412' || userId =='E1406' || userId =='E1357'">
										<i class="fa fa-print"></i> EVG Export
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="draftexportXl" class="btn btn-primary"
										data-ng-click="draftexcel(bookingSummary);" type="button">
										<i class="fa fa-print"></i> Export Draft Booking Excel
									</button>
								</security:authorize>
							</div>
						</div>
					</div>


				 <div class="table-responsive ">
			<scrollable-table watch="summaryReportList" resizable style="height: 520px;">
					<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
						class="table table-striped table-hover dataTable no-footer booksfixed">
						<thead class="tr-thead dataTables-Main-Head">
							<tr ng-if="summaryReportList.length > 0">
								<th class="width_6" data-ng-repeat="column in messageHeaderList"
									data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
							</tr>
						</thead>

						<tbody class="tr-tbody"
							ng-repeat="bookingSummary in summaryReportList"
							ng-init="$rowIndex = $index" ng-if="summaryReportList.length > 0">
							<tr>
								<td class="width_6 padding-number-align text-center "
									data-ng-repeat="column in messageHeaderList"
									data-ng-class={hide:(!column.visible)}><span
									ng-if="column.id!='documentUpload'"> <span
										ng-if="$index > 1 || ($index<=1 )">{{bookingSummary[column.id]}}</span>
								</span> <span ng-if="column.id=='documentUpload'"> <i
										class="fa fa-upload text-success text"
										data-ng-click="fileUpload(bookingSummary)"
										tooltip="File Upload"></i> <a id="fileExport" class="link"
										ng-if="bookingSummary.docFile!=null && bookingSummary.docFile!=''"
										href="{{bookingSummary.docFile}}" download> <span>
												<i class="fa  fa-download text-success text"
												data-ng-click="fileDownload(bookingSummary,$rowIndex)"></i>
										</span></a>

								</span></td>
							</tr>
							<tr
								ng-if="summaryReportList[$index].pol != summaryReportList[$index+1].pol || summaryReportList[$index].pod != summaryReportList[$index+1].pod ">

								<th class="width_6 th-total" colspan="11" style="color: red"><span
									class="tool-tip-span">Total for
										{{summaryReportList[$index].pol}} to
										{{summaryReportList[$index].pod}}</span></th>
								<th class="width_6 text-center th-total" style="color: red"
									data-ng-repeat="column in messageHeaderList" ng-if="$index>10"
									data-ng-class={hide:(!column.visible)}><span
									ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special' &&  column.id !='billingTerms'  &&  column.id !='billingTerms' &&  column.id !='wo'">{{summaryReportList|sumByST:column.id:bookingSummary.pol:bookingSummary.pod}}</span>
									<span
									ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'|| column.id=='special'|| column.id=='billingTerms' || column.id=='wo'">-</span>
								</th>
							</tr>
						</tbody>
						<tbody ng-repeat="bookingSummary in summaryReportList"
							ng-if="summaryReportList.length < 0">
							<tr>
								<td colspan="6" class="text-center">No Records Found</td>
							</tr>
						</tbody>
						<tfoot ng-if="summaryReportList.length > 0">
							<tr>
								<th colspan="11" class="th-total" style="color: #0f766e">Grand 
									Total</th>
								<th class="width_6 text-center th-total" style="color: #0f766e"
									data-ng-repeat="column in messageHeaderList" ng-if="$index>10"
									data-ng-class={hide:(!column.visible)}><span
									ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special' &&  column.id !='billingTerms'  &&  column.id !='wo' ">{{summaryReportList|sumGrand:column.id}}</span>
									<span
									ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'|| column.id=='special'|| column.id=='billingTerms'|| column.id=='wo'"></span>
								</th>
							</tr>
						</tfoot>
					</table>
 					 </scrollable-table>
 					 </div>
				</div>
				<!-- /table-responsive -->
<!-- 				<table id="dt_basic " -->
<!-- 					class="table table-striped table-bordered table-hover dataTable no-footer width_75" -->
<!-- 					role="grid" ng-if="slotReportList.length > 0"> -->
<!-- 					<thead> -->
<!-- 						<tr> -->
<!-- 							<th class="width_6 text-center th-total">POL</th> -->
<!-- 							<th class="width_6 text-center th-total ">POD</th> -->
<!-- 							<th class="width_12 text-center th-total" colspan="6" -->
<!-- 								ng-repeat="slothdr in slotheader">{{slothdr}}</th> -->
<!-- 							<th class="width_12 text-center th-total" colspan="6">Total</th> -->
<!-- 						</tr> -->
<!-- 						<tr class="width_12"> -->
<!-- 							<th colspan=2>&nbsp;</th> -->
<!-- 							<th colspan="6" ng-repeat="slotReportList in slotheader"> -->
<!-- 								<table class="width_100" id="bk_summary"> -->
<!-- 									<tr> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[0]}}</th> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[1]}}</th> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[2]}}</th> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">Flexi20</th> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">Flexi40</th> -->
<!-- 										<th class="ng-binding width_6 text-center" align="right">Wt</th> -->
<!-- 									</tr> -->
<!-- 								</table> -->
<!-- 							</th> -->
<!-- 							<th>{{totContainerHdr[0]}}</th> -->
<!-- 							<th>{{totContainerHdr[1]}}</th> -->
<!-- 							<th>{{totContainerHdr[2]}}</th> -->
<!-- 							<th>Flx20</th> -->
<!-- 							<th>Flx40</th> -->
<!-- 							<th class="width_6">Total Wt</th> -->
<!-- 						</tr> -->
<!-- 					</thead> -->
<!-- 					<tbody ng-repeat="slotReport in slotReportList"> -->
<!-- 						<tr> -->
<!-- 							<td class="width_6   text-center" -->
<!-- 								ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL  || slotReportList[$index].POD != slotReportList[$index-1].POD">{{ -->
<!-- 								slotReport.POL}}</td> -->
<!-- 							<td class="width_6  text-center" -->
<!-- 								ng-if="slotReportList[$index].POD != slotReportList[$index-1].POD || slotReportList[$index].POL != slotReportList[$index-1].POL">{{ -->
<!-- 								slotReport.POD}}</td> -->
<!-- 							<td class="width_6">{{slotReport.POL}}</td>
<!--       <td class="width_6">{{slotReport.POD}}</td> --> 
<!-- 							<td colspan="6" ng-repeat="slothed in slotheader"> -->
<!-- 								<table class="width_100" id="slotheadertd"> -->
<!-- 									<tr> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum20}}</td> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum40}}</td> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].totaltues}}</td> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].flexii20}}</td> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].flexii40}}</td> -->
<!-- 										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].totlWeight}}</td> -->
<!-- 									</tr> -->
<!-- 								</table> -->
<!-- 							</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.sum20}}</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.sum40}}</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totaltues}}</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.flexii20}}</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.flexii40}}</td> -->
<!-- 							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totlWeight}}</td> -->
<!-- 						</tr> -->
<!-- 						For Sub Total -->
<!-- 						<tr> -->
<!-- 						<tr -->
<!-- 							ng-if="slotReportList[$index].POL != slotReportList[$index+1].POL"> -->
<!-- 							<th colspan="2" class="th-total" style="color: red"><span -->
<!-- 								class="tool-tip-span">Sub Total for -->
<!-- 									{{slotReportList[$index].POL}}</span></th> -->
<!-- 							 <th colspan="2">Sub Total</th> -->
<!-- 							<th colspan="6" ng-repeat="slothed in slotheader" -->
<!-- 								style="color: red" class="th-total"> -->
<!-- 								<table style="width: 100%"> -->
<!-- 									<tr> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</th> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</th> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</th> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'flexii20':slotReport.POL}}</th> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'flexii40':slotReport.POL}}</th> -->
<!-- 										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</th> -->
<!-- 									</tr> -->
<!-- 								</table> -->
<!-- 							</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'sum20':slotReport.POL}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'sum40':slotReport.POL}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'totaltues':slotReport.POL}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'flexii20':slotReport.POL}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'flexii40':slotReport.POL}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL' -->
<!-- 								:'totlWeight':slotReport.POL}}</th> -->
<!-- 						</tr> -->
<!-- 						End For Sub Total -->
<!-- 					</tbody> -->
<!-- 					<tfoot> -->
<!-- 						<tr> -->
<!-- 							<th colspan="2" class="th-total" style="color: #0f766e">Grand -->
<!-- 								Total</th> -->
<!-- 							<th colspan="6" ng-repeat="slothed in slotheader" -->
<!-- 								class="th-total"> -->
<!-- 								<table class="table-striped width_100"> -->
<!-- 									<tr> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum20'}}</th> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum40'}}</th> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totaltues'}}</th> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'flexii20'}}</th> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'flexii40'}}</th> -->
<!-- 										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totlWeight'}}</th> -->
<!-- 									</tr> -->
<!-- 								</table> -->
<!-- 							</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'sum20'}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'sum40'}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'totaltues'}}</th> -->
<!-- 								<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'flexii20'}}</th> -->
<!-- 								<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'flexii40'}}</th> -->
<!-- 							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL' -->
<!-- 								:'totlWeight'}}</th> -->
<!-- 						</tr> -->
<!-- 					</tfoot> -->
<!-- 				</table> -->
				
				
				
				
				
				
				<table style="width: 100%" align=center ng-if="slotReportList.length > 0">
											<tr>
												<td>
													<table bgcolor=subcolor1 style="width: 100%" >
														<tr>
															<td>
																<table cellspacing="0" cellpadding="0"
																	bordercolor="#808080" border="1" bgcolor="#ffffff" style="width: 75%" >

																	<tr class="subcolor1" style=" background-color: #42a5f5">
																		<td class="text-center" rowspan=2><span
																			class=bold>POL</span></td>
																		<td class="text-center" rowspan=2><span
																			class=bold>POD</span></td>
																		<td class="text-center" colspan=5
																			style='text-align: center;'
																			data-ng-repeat="slothdr in slotheader"><span
																			class="bold padding-spac">{{slothdr}}</span></td>
																		<td colspan=5 class="text-center"><span
																			class="bold padding-spac">Total</span></td>
																	</tr>
																	<tr class="subcolor1" style=" background-color: #42a5f5">
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"
																			data-ng-repeat-start="slotReportList in slotheader"><span
																			class="bold padding-spac">{{totContainerHdr[0]}}</span></td>
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span
																			class="bold padding-spac">{{totContainerHdr[1]}}</span></td>


																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span
																			class="bold padding-spac">{{totContainerHdr[2]}}</span></td>
<!-- 																		<td -->
<!-- 																			class="text-center padding-both-side-2 padding-top-bottom-2"><span -->
<!-- 																			class="bold padding-spac">Flexi20</span></td> -->
<!-- 																			<td -->
<!-- 																			class="text-center padding-both-side-2 padding-top-bottom-2"><span -->
<!-- 																			class="bold padding-spac">Flexi40</span></td> -->
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span class="bold">WT</span></td>
																			<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"
																			data-ng-repeat-end><span class="bold">Slot Loss</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">20'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">40'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Total Teus</span></td>
<!-- 																		<td class="text-center padding-both-side-2"><span -->
<!-- 																			class="bold padding-spac">Flx 20</span></td> -->
<!-- 																		<td class="text-center padding-both-side-2"><span -->
<!-- 																			class="bold padding-spac">Flx 40</span></td> -->
																			<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Total Wt</span></td>
																			<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Total Slot Loss</span></td>

																	</tr>
																	<tbody data-ng-repeat="slotReport in slotReportList">
																		<!-- <tr class="hide"> <td ng-model="pindex = $index"></td></tr> -->
																		<tr class=" padding-spac"
																			ng-if="$index==0 || slotReportList[$index].POL == slotReportList[$index-1].POL">

																			<td class='text-center'>{{slotReportList[$index].POL}}</td>
																			<td class='text-center'>{{slotReportList[$index].POD}}</td>
																			<td
																				data-ng-repeat-start="slothed in slotheader track by $index"
																				class='text-right padding-right-3'
																				style='text-align: right;'>
																				{{slotReport[slothed].sum20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport[slothed].sum40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport[slothed].totaltues}}</td>
<!-- 																				<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport[slothed].flexii20}}</td> -->
<!-- 																				<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport[slothed].flexii40}}</td> -->
																			<td style='text-align: right;'>{{slotReport[slothed].totlWeight}}</td>
																			<td data-ng-repeat-end class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport[slothed].slotLoss}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.sum20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.sum40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.totaltues}}</td>
<!-- 																			<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport.TOTAL.flexii20}}</td> -->
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReport.TOTAL.flexii40}}</td> -->
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport.TOTAL.totlWeight}}</td>
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport.TOTAL.slotLoss}}</td>
																		</tr>
																		<tr class=" padding-spac"
																			ng-if="$index!=0 && slotReportList[$index].POL != slotReportList[$index-1].POL">

																			<td class='text-center'>{{slotReportList[$index].POL}}</td>
																			<td class='text-center'>{{slotReportList[$index].POD}}</td>
																			<td
																				data-ng-repeat-start="slothed in slotheader track by $index"
																				class='text-right padding-right-3'
																				style='text-align: right;'>
																				{{slotReport[slothed].sum20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport[slothed].sum40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport[slothed].totaltues}}</td>
<!-- 																				<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport[slothed].flexii20}}</td> -->
<!-- 																				<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport[slothed].flexii40}}</td> -->
																			<td style='text-align: right;'>{{slotReport[slothed].totlWeight}}</td>
																				<td data-ng-repeat-end class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport[slothed].slotLoss}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.sum20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.sum40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReport.TOTAL.totaltues}}</td>
<!-- 																			<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReport.TOTAL.flexii20}}</td> -->
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReport.TOTAL.flexii40}}</td> -->
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport.TOTAL.totlWeight}}</td>
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReport.TOTAL.slotLoss}}</td>
																		</tr>
																		<tr class=" padding-spac"
																			ng-if="$index!=0 && slotReportList[$index].POL != slotReportList[$index+1].POL"
																			class="table_custom1Colors" style='color: green;' >
																			<td colspan=2>Sub Total For {{slotReportList[$index].POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'
																				data-ng-repeat-start="slothed in slotheader track by $index ">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</td>
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'flexii20':slotReport.POL}}</td> -->
<!-- 																				<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'flexii40':slotReport.POL}}</td> -->
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</td>
																			<td data-ng-repeat-end
																				class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'slotLoss':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'sum20':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'sum40':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'totaltues':slotReport.POL}}</td>
<!-- 																			<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'flexii20':slotReport.POL}}</td> -->
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'flexii40':slotReport.POL}}</td> -->
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'totlWeight':slotReport.POL}}</td>
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'slotLoss':slotReport.POL}}</td>

																		</tr>
																		<tr class=" padding-spac"
																			ng-if="$index==0 && slotReportList[$index].POL != slotReportList[$index+1].POL"
																			class="table_custom1Colors" style='color: green;' >
																			<td colspan=2>Sub Total For {{slotReportList[$index].POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'
																				data-ng-repeat-start="slothed in slotheader track by $index ">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</td>
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'flexii20':slotReport.POL}}</td> -->
<!-- 																				<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'flexii40':slotReport.POL}}</td> -->
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</td>
																			<td data-ng-repeat-end
																				class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:slothed:'slotLoss':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'sum20':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'sum40':slotReport.POL}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'totaltues':slotReport.POL}}</td>
<!-- 																			<td class='text-right padding-right-3' -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'flexii20':slotReport.POL}}</td> -->
<!-- 																			<td class="text-right padding-right-3" -->
<!-- 																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'flexii40':slotReport.POL}}</td> -->
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'totlWeight':slotReport.POL}}</td>
																				<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotReportList|sumSubTot:'TOTAL':'slotLoss':slotReport.POL}}</td>

																		</tr>

																	</tbody>
																	<tbody>


																		<tr
																			class="table_customGrandTotalColor  padding-spac"
																			style='color: blue;'>
																			<td colspan=2>Grand Total</td>
																			<td
																				data-ng-repeat-start="slothed in slotheader"
																				class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'sum20'}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'sum40'}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'totaltues'}}</td>
<!-- 																			<td class="text-right" style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'flexii20'}}</td> -->
<!-- 																			<td class="text-right" style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'flexii40'}}</td> -->
																			<td style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'totlWeight'}}</td>
																			<td data-ng-repeat-end class="text-right"
																				style='text-align: right;'>{{slotReportList|sumGrandtotal:slothed:'slotLoss'}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'sum20'}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'sum40'}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'totaltues'}}</td>
<!-- 																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'flexii20'}}</td> -->
<!-- 																			<td class='text-right' style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'flexii40'}}</td> -->
																			<td class="text-right" style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'totlWeight'}}</td>
																			<td class="text-right" style='text-align: right;'>{{slotReportList|sumGrandtotal:'TOTAL':'slotLoss'}}</td>
																		</tr>
																		
																			<tr
																			class="table_customGrandTotalColor  padding-spac"
																			style='color: blue;'>
																			<td colspan=2>BTL</td>
																			<td
																				data-ng-repeat-start="slothed in slotheader"
																				class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td style='text-align: right;'></td>
																			<td data-ng-repeat-end class="text-right"
																				style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'>{{btlTotTeus}}</td>
																			<td class="text-right" style='text-align: right;'>{{btlTotWeight}}</td>
																			<td class="text-right" style='text-align: right;'></td>
																		</tr>
																		
																			<tr
																			class="table_customGrandTotalColor  padding-spac"
																			style='color: blue;'>
																			<td colspan=2>Balance Space Available</td>
																			<td
																				data-ng-repeat-start="slothed in slotheader"
																				class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td style='text-align: right;'></td>
																			<td data-ng-repeat-end class="text-right"
																				style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'></td>
																			<td class='text-right' style='text-align: right;'> {{ btlTotTeus - (slotReportList | sumGrandtotal:'TOTAL':'totaltues') }}</td>
																			<td class="text-right" style='text-align: right;'>{{ btlTotWeight - (slotReportList | sumGrandtotal:'TOTAL':'totlWeight') }}</td>
																			<td class="text-right" style='text-align: right;'></td>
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
				
				
				
				
				
				
				
				
				
				<div class="row p-t-10" ng-if="slotReportList.length > 0">
					<div class="col-md-12">
						<div class="col-md-6">
							<div class="form-group">
								<label class="col-md-4 control-label">File Name</label>
								<div class="col-md-5">
									<input type="text" ng-model="book.filename"
										class="form-control input-sm ">
								</div>
							</div>
						</div>
						<div class="col-md-6">
							<div class="form-group">
								<label class="col-md-4 control-label">Email Id</label>
								<div class="col-md-5">
									<input type="text" ng-model="book.email"
										class="form-control input-sm ">
								</div>
								<button class="btn btn-success"
									data-ng-click="sendEmail(bookingSummary,summaryReportList);">
									<i class="fa fa-envelope"></i> Send Email
								</button>
							</div>
						</div>
					</div>
				</div>
				<table ng-if="slotReportList.length == 0">
					<tr>
						<td><B>No Records Found</B></td>
					</tr>
				</table>
		</div>
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="col-sm-6 col-md-6 col-lg-6">
					<table class="table table-striped table-hover"
						ng-if="allocationList.length >0">
						<tbody st-table="displayedCollection" st-safe-src="allocationList">
							<tr>
								<th class="subTable-brs text-center" colspan=12>Vessel
									Allocation</th>
							</tr>
							<tr>
								<th rowspan=2 colspan=2 class="subTable-brs text-center">JV
									Share</th>
								<th rowspan=2 colspan=2 class="subTable-brs text-center">Slot</th>
								<th colspan=2 class="subTable-brs text-center">Allocation</th>
								<th colspan=2 class="subTable-brs text-center">Loadings</th>
								<th colspan=2 class="subTable-brs text-center">Utilization</th>
							</tr>
							<tr>
								<th class="width_2 subTable-brs text-center">Teus</th>
								<th class="width_2 subTable-brs text-center">Tons</th>
								<th class="width_2 subTable-brs text-center">Teus</th>
								<th class="width_2 subTable-brs text-center">Tons</th>
								<th class="width_2 subTable-brs text-center">Teus</th>
								<th class="width_2 subTable-brs text-center">Tons</th>

							</tr>
							<tr
								ng-repeat="objallocation in displayedCollection track by $index">
								<td class="width_2 subTable-brs" colspan=2>{{objallocation.slotallocpercentage}}</td>
								<td class="width_2 subTable-brs" colspan=2>{{objallocation.slotName}}</td>
								<td class="width_2 subTable-brs">{{objallocation.slotallocteus}}</td>
								<td class="width_2 subTable-brs">{{objallocation.slotallocweight}}</td>
								<td class="width_2 subTable-brs">{{objallocation.utilizedTues}}</td>
								<td class="width_2 subTable-brs">{{objallocation.utilizedWeight}}</td>
								<td class="width_2 subTable-brs">{{objallocation.slotutilpercentage}}</td>
								<td class="width_2 subTable-brs">{{objallocation.slotweightpercentage}}</td>
							</tr>
						</tbody>
						<!--         <tbody st-table="displayedCollection1" st-safe-src="priorityList">
        <tr>
        <th class="subTable-brs text-center" colspan=4>Total Teus</th>
        <td class="width_2 subTable-brs text-center" colspan=2>{{totalallocation}}</td>
         <td class="width_2 subTable-brs text-center" colspan=2>{{totalutilized}}</td>
             <td class="width_2 subTable-brs text-center" colspan=2></td>
        </tr>
       </tbody> -->
					</table>
				</div>
				<!-- //6 -->
				<div class="col-sm-6 col-md-6 col-lg-6">
					<div id="container"></div>
				</div>

			</div>
			<!-- //12 -->
		</div>
		<!-- /row -->
		<table ng-if=" allocationList.length == 0">
			<tr>
				<td><B>No Allocation Found</B></td>
			</tr>
		</table>


		</form>
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<span class="padding-left-10"> <a
					class="btn btn-success btn-sm" data-ng-click="helpVideo()">
						Booking Summary Help </a>
				</span>
			</div>
		</div>
	</div>
</div>
</div>
<script type="text/ng-template" id="bookingSummaryHelpModal">
<div class="modal-header"> Booking Summary Help </div>
<div class="row">
<div class="width_97 m-n-auto">
	<iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='1024' height='500' src='feederhelpvideos/Booking_Summary.mp4'
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="bookiFileUpload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"   />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadBookFile()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>