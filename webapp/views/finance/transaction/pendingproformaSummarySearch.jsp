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
		<!-- <div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales And Marketing</a></li>
				<li><a x-ui-sref="app.master.vessel">Customer Service
						Department</a></li>
				<li><a x-ui-sref="app.salesmarketing.proformabookingsummary.search">Pending Proforma</a></li>
			</ol>
		</div> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="bookingSummaryForm" role="form"
				ng-submit="getbookingSummaryReport(pendingproformasummaryForm,pendingproformasummary)"
				novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="vesselList"
										property="pendingproformasummary.vesselId" id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">POL</label>
								<div class="col-md-7 inputGroupContainer">
									<!-- 	<selectivity  list="polList" property="bookingSummary.polwithSeq" id="polwithSeq"></selectivity> -->

									<select ng-model="pendingproformasummary.polMultiSelectList"
										multiple="multiple" id="pol" name="pol"
										ng-options="option for option in polList"></select>
								</div>
							</div>
							
							
							
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">BookingDtlId</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control" 
										ng-model="pendingproformasummary.bookDtlId" id="bookDtlId"
										/>	
							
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
										property="pendingproformasummary.voyageNo" id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">POD</label>
								<div class="col-md-7 inputGroupContainer">
									<!-- <selectivity  list="podList" property="bookingSummary.podwithSeq" id="podwithSeq"></selectivity> -->
									<select ng-model="pendingproformasummary.podMultiSelectList"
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
									<selectivity list="slotList" property="pendingproformasummary.slot"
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
									<selectivity list="stackList" property="pendingproformasummary.stack"
										id="stack_id"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				
	
	
	
	
	
	
	
	
	
	
	 <div align="center">
			
				<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button" 
							data-ng-click=searchpendingproformadtl()>
							<i class="fa fa-search"></i> Pending to be Proforma
						</button>

				</security:authorize>
				
			
				
				<button id="exportPlXl" class="btn btn-success"
									data-ng-click="searchpendingtobefreight()" type="button" >
									<i class="fa fa-search"></i>Pending to be Freight
								</button>
				</div>
				
				
				
								
			
		</div> 
	
	
		<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection" data-ng-if="proforma">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>

		<div class="panel-body float-left padding-0">
			<div class="table-responsive " >
				  <table class="table table-striped b-t b-light table-hover dataTable no-footer">
					<!-- //class="table table-striped table-bordered table-hover dataTable no-footer"> -->
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- <th class="width_1"></th> -->
							<th class="sorting width_1" st-sort="bookDtlId">BookingDtlID</th>
							<th class="sorting width_1" st-sort="vesselId">Vessel</th>
							<th class="sorting width_1" st-sort="voyageNo">Voyage</th>
							<th class="sorting width_1" st-sort="pol">Pol</th>
							<th class="sorting width_1" st-sort="pod">Pod</th>
							<th class="sorting width_1" st-sort="customer">Mlo</th>
					        <th class="sorting width_1" st-sort="slot">Slot</th>
							<th class="sorting width_1" st-sort="createdBy">Created By</th>
							
						<!-- 	<th class="sorting width_10">Wo No</th> -->
							
						


							
						</tr>

					</thead>
					<tbody>
				 	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,pendingproformasummary) in displayedCollection">

						     <td class="width_6" ng-bind="pendingproformasummary.bookDtlId"></td>
							<td class="width_6" ng-bind="pendingproformasummary.vesselId"></td>
							<td class="width_8" ng-bind="pendingproformasummary.voyageNo"></td>
							<td class="width_10" ng-bind="pendingproformasummary.pol"></td>
							<td class="width_8" ng-bind="pendingproformasummary.pod"></td>
							<td class="width_4" ng-bind="pendingproformasummary.customer"></td>
							<td class="width_4" ng-bind="pendingproformasummary.slot"></td>
							<td class="width_6" ng-bind="pendingproformasummary.createdBy"></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
	
	
	
	
	
	
	
	
		<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1" data-ng-if="freight">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							
							<th class="sorting width_6" st-sort="invoiceNo">Invoice No.</th>
							<th class="sorting width_6" st-sort="blno">Booking No.</th>
							<th class="sorting width_6" st-sort="quotationNo">Quotation</th>
							<th class="sorting width_8" st-sort="invoiceDate">Invoice
								Dt.</th>
							<th class="sorting width_10" st-sort="vessel">Vessel</th>
							<th class="sorting width_10" st-sort="voyage">Voyage</th>
							<th class="sorting width_5" st-sort="pol">Pol</th>
							<th class="sorting width_5" st-sort="pod">pod</th>
							<th class="sorting width_8" st-sort="customer">Customer</th>
							<th class="sorting width_8" st-sort="payerName">Payer</th>
							<th class="sorting width_8" st-sort="createdBy">Created By</th>
						
							<th class="sorting width_8">Alloc. Receipt (Proforma)</th>
							
							<!-- <th class="sorting width_8">Ref. No</th> -->


							
						</tr>

					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="($index,pendingproformasummary) in rowCollection1">

						
							
                            <td class="width_6" ng-bind="pendingproformasummary.invoiceNo"></td>  
							<td class="width_6" ng-bind="pendingproformasummary.bookDtlId"></td>
							<td class="width_6" ng-bind="pendingproformasummary.quotationNo"></td>
							<td class="width_8" ng-bind="pendingproformasummary.invoiceDate"></td>
							<td class="width_10" ng-bind="pendingproformasummary.vesselId"></td>
							<td class="width_8" ng-bind="pendingproformasummary.voyageNo"></td>
							<td class="width_4" ng-bind="pendingproformasummary.pol"></td>
							<td class="width_4" ng-bind="pendingproformasummary.pod"></td>
							<td class="width_6" ng-bind="pendingproformasummary.customer"></td>
							<td class="width_8" ng-bind="pendingproformasummary.payerName"></td>
							<td class="width_8" ng-bind="pendingproformasummary.createdBy"></td>
						
							<td class="width_8" ng-bind="pendingproformasummary.allotedReceipt"></td>
							<!-- <td class="width_8" ng-bind="objTranslationItem.ref_no"></td> -->

							
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
	
	</div>
	
	
	</form>
	
	</div>
</div>
</div>

 
  