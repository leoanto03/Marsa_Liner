<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
/* #bk_summary{height: 57px;} */
.ngdialog-content {
	width: 76% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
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
				<li><a x-ui-sref="app.salesmarketing.proformabookingsummary.search">Proforma Invoice Request</a></li>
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
								<label class="col-md-4 col-md-offset-1 control-label">Vessel<span style="color: red;"> * </span></label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="vesselList"
										property="bookingSummary.vesselId" id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">POL<span style="color: red;"> * </span></label>
								<div class="col-md-7 inputGroupContainer">
									<!-- 	<selectivity  list="polList" property="bookingSummary.polwithSeq" id="polwithSeq"></selectivity> -->

									<select ng-model="bookingSummary.polMultiSelectList"
										multiple="multiple" id="pol" name="pol"
										ng-options="option for option in polList"></select>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Customer</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="customerList" property="bookingSummary.mlo" name="mlo" 
										id="mlo_id" ng-model="bookingSummary.mlo"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage<span style="color: red;"> * </span></label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="voyageList"
										property="bookingSummary.voyageNo" id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">POD<span style="color: red;"> * </span></label>
								<div class="col-md-7 inputGroupContainer">
									<!-- <selectivity  list="podList" property="bookingSummary.podwithSeq" id="podwithSeq"></selectivity> -->
									<select ng-model="bookingSummary.podMultiSelectList"
										multiple="multiple" id="pod" name="pod"
										ng-options="option for option in podList"></select>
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
								<label class="col-md-4 col-md-offset-1 control-label">Stack</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="stackList" property="bookingSummary.stack"
										id="stack_id"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-12 col-md-4 col-lg-4 "></div>
					<!-- <div class="col-md-12 col-md-4 col-lg-4 ">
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
					</div> -->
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
				<div ng-if="messageHeaderList.length > 0">

					<div>
						<header id="btntoggle" data-role="heading"
							class="btn btn-default col-sm-12 col-md-12 col-lg-12"
							data-ng-click="isCollapsed = !isCollapsed">
							<div class="row">
								<a>Report Header</a>
							</div>
						</header>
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
									<button class="btn btn-primary" id="exportPendingXL" title="Customer wise report"
										data-ng-click="getexcelPending(bookingSummary,summaryReportList);" type="button">
										<i class="fa fa-excel"></i> Proforma Report
									</button>
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="exportXl" class="btn btn-primary"
										data-ng-click="excel(bookingSummary,summaryReportList);"
										type="button">
										<i class="fa fa-print"></i> Export Excel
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
									data-ng-class={hide:(!column.visible)}>
									
									<span> <span
										ng-if="($index == 0 && summaryReportList[$rowIndex].status == '')"><i	class="fa fa-check-circle text-success text" data-ng-click="sendRequest(bookingSummary)"
										tooltip="Proforma Invoice Request"  ></i></span>
										<span
										ng-if="($index == 0 && summaryReportList[$rowIndex].status == 'Pending')"><i	class="fa fa-trash text-danger-dker text" data-ng-click="hideCheck || cancelRequest(bookingSummary)"
										tooltip="Cancel Invoice Request"></i></span>
										<span
										ng-if="($index == 0 && summaryReportList[$rowIndex].status == 'Proforma Invoice generated' || summaryReportList[$rowIndex].status == 'Proform Invoice deactivated' || summaryReportList[$rowIndex].status == 'Frieght Invoice generated' || summaryReportList[$rowIndex].status == 'No Quotation')"></span>
								</span>
								
								
								
								<span
									ng-if="column.id!='documentUpload'"> <span
										ng-if="$index >= 1">{{bookingSummary[column.id]}}</span>
								</span> 
									
									
								<%--  	<span
									ng-if="column.id!='documentUpload'"> <span
										ng-if="$index > 1 || ($index<=1 && (summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol || summaryReportList[$rowIndex].pod != summaryReportList[$rowIndex-1].pod))">{{bookingSummary[column.id]}}</span>
								</span>   --%>
								
														
								</td>
							</tr>
							<tr
								ng-if="summaryReportList[$index].pol != summaryReportList[$index+1].pol || summaryReportList[$index].pod != summaryReportList[$index+1].pod ">

								<th class="width_6 th-total" colspan="12" style="color: red"><span
									class="tool-tip-span">Total for
										{{summaryReportList[$index].pol}} to
										{{summaryReportList[$index].pod}} </span>
										<span class="tool-tip-span" style="color: #202020; font-size: 13px;margin-left: 10px"> Sailing Date : {{summaryReportList[$index].sailingDate}} </span></th>
								<th class="width_6 text-center th-total" style="color: red"
									data-ng-repeat="column in messageHeaderList" ng-if="$index>11"
									data-ng-class={hide:(!column.visible)}><span
									ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special' &&  column.id !='billingTerms'  &&  column.id !='billingTerms' &&  column.id !='wo' &&  column.id !='status' &&  column.id !='bookDtlId'">{{summaryReportList|sumByST:column.id:bookingSummary.pol:bookingSummary.pod}}</span>
									<span
									ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'|| column.id=='special'|| column.id=='billingTerms' || column.id=='wo' || column.id=='status' || column.id=='bookDtlId'">-</span>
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
								<th colspan="12" class="th-total" style="color: #0f766e">Grand
									Total</th>
								<th class="width_6 text-center th-total" style="color: #0f766e"
									data-ng-repeat="column in messageHeaderList" ng-if="$index>11"
									data-ng-class={hide:(!column.visible)}><span
									ng-if="column.id!='remarks'  && column.id!='exvoyage' && column.id !='stack' && column.id!='imCharge' && column.id!='invoiceTo' && column.id!='shipment' && column.id !='special' &&  column.id !='billingTerms'  &&  column.id !='wo' &&  column.id !='status' &&  column.id !='bookDtlId' ">{{summaryReportList|sumGrand:column.id}}</span>
									<span
									ng-if="column.id=='remarks' || column.id=='exvoyage' || column.id=='stack' || column.id=='imCharge' || column.id=='invoiceTo' || column.id=='shipment'|| column.id=='special'|| column.id=='billingTerms'|| column.id=='wo' || column.id=='status' || column.id=='bookDtlId' "></span>
								</th>
							</tr>
						</tfoot>
					</table>
				</div>
				<!-- /table-responsive -->
				<table id="dt_basic "
					class="table table-striped table-bordered table-hover dataTable no-footer width_75"
					role="grid" ng-if="slotReportList.length > 0">
					<thead>
						<tr>
							<th class="width_6 text-center th-total">POL</th>
							<th class="width_6 text-center th-total ">POD</th>
							<th class="width_12 text-center th-total" colspan="4"
								ng-repeat="slothdr in slotheader">{{slothdr}}</th>
							<th class="width_12 text-center th-total" colspan="4">Total</th>
						</tr>
						<tr class="width_12">
							<th colspan=2>&nbsp;</th>
							<th colspan="4" ng-repeat="slotReportList in slotheader">
								<table class="width_100" id="bk_summary">
									<tr>
										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[0]}}</th>
										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[1]}}</th>
										<th class="ng-binding width_6 text-center" align="right">{{totContainerHdr[2]}}</th>
										<th class="ng-binding width_6 text-center" align="right">Wt</th>
									</tr>
								</table>
							</th>
							<th>{{totContainerHdr[0]}}</th>
							<th>{{totContainerHdr[1]}}</th>
							<th>{{totContainerHdr[2]}}</th>
							<th class="width_6">Total Wt</th>
						</tr>
					</thead>
					<tbody ng-repeat="slotReport in slotReportList">
						<tr>
							<td class="width_6   text-center"
								ng-if="slotReportList[$index].POL != slotReportList[$index-1].POL  || slotReportList[$index].POD != slotReportList[$index-1].POD">{{
								slotReport.POL}}</td>
							<td class="width_6  text-center"
								ng-if="slotReportList[$index].POD != slotReportList[$index-1].POD || slotReportList[$index].POL != slotReportList[$index-1].POL">{{
								slotReport.POD}}</td>
							<!-- <td class="width_6">{{slotReport.POL}}</td>
      <td class="width_6">{{slotReport.POD}}</td> -->
							<td colspan="4" ng-repeat="slothed in slotheader">
								<table class="width_100" id="slotheadertd">
									<tr>
										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum20}}</td>
										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].sum40}}</td>
										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].totaltues}}</td>
										<td class="width_6  padding-number-align text-center">{{slotReport[slothed].totlWeight}}</td>
									</tr>
								</table>
							</td>
							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.sum20}}</td>
							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.sum40}}</td>
							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totaltues}}</td>
							<td class="width_6  padding-number-align text-center th-total">{{slotReport.TOTAL.totlWeight}}</td>
						</tr>
						<!-- For Sub Total -->
						<tr>
						<tr
							ng-if="slotReportList[$index].POL != slotReportList[$index+1].POL">
							<th colspan="2" class="th-total" style="color: red"><span
								class="tool-tip-span">Sub Total for
									{{slotReportList[$index].POL}}</span></th>
							<!--  <th colspan="2">Sub Total</th> -->
							<th colspan="4" ng-repeat="slothed in slotheader"
								style="color: red" class="th-total">
								<table style="width: 100%">
									<tr>
										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum20':slotReport.POL}}</th>
										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'sum40':slotReport.POL}}</th>
										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totaltues':slotReport.POL}}</th>
										<th class="width_6  text-center">{{slotReportList|sumSubTot:slothed:'totlWeight':slotReport.POL}}</th>
									</tr>
								</table>
							</th>
							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL'
								:'sum20':slotReport.POL}}</th>
							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL'
								:'sum40':slotReport.POL}}</th>
							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL'
								:'totaltues':slotReport.POL}}</th>
							<th class="width_6  text-center th-total" style="color: red">{{slotReportList|sumSubTot:'TOTAL'
								:'totlWeight':slotReport.POL}}</th>
						</tr>
						<!-- End For Sub Total -->
					</tbody>
					<tfoot>
						<tr>
							<th colspan="2" class="th-total" style="color: #0f766e">Grand
								Total</th>
							<th colspan="4" ng-repeat="slothed in slotheader"
								class="th-total">
								<table class="table-striped width_100">
									<tr>
										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum20'}}</th>
										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'sum40'}}</th>
										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totaltues'}}</th>
										<th class="width_6  text-center " style="color: #0f766e">{{slotReportList|sumGrandtotal:slothed:'totlWeight'}}</th>
									</tr>
								</table>
							</th>
							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL'
								:'sum20'}}</th>
							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL'
								:'sum40'}}</th>
							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL'
								:'totaltues'}}</th>
							<th class="width_6  text-center th-total" style="color: #0f766e">{{slotReportList|sumGrandtotal:'TOTAL'
								:'totlWeight'}}</th>
						</tr>
					</tfoot>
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
		<!-- <div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<span class="padding-left-10"> <a
					class="btn btn-success btn-sm" data-ng-click="helpVideo()">
						Booking Summary Help </a>
				</span>
			</div>
		</div> -->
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
 
<script type="text/ng-template" id="proformaInvoiceRequest">

<div class="modal-header" style="padding-top:300ox;"> Are you sure to send Proforma Invoice Request? </div>
<div class="row">
</div>
<div class="modal-footer">
	<!-- <button class="btn btn-info" type="button" ng-click="SendConfirm()">Proforma Request Only</button> -->
	<button class="btn btn-info" type="button" ng-click="SendConfirmBoth()" style="background-color: orange;border-color: orange;font-weight:bold;">Request both Proforma Request & Invoice</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
 
 <script type="text/ng-template" id="proformaInvoiceCancel">

<div class="modal-header"> Are you sure to Cancel Proforma Invoice Request? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="CancelConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script> 
 
  