
<style>
.ngdialog-content {
	width: 100% !important
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a>Transactions</a></li>

				<li><a>Stack Usage - Rebill Summary</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tsreportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">From Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="fromDate">
										<ng-bs3-datepicker data-ng-model="stack.fromDate" id="fromDate"
											name="fromDate" friendly-name="Invoice Date" />
									</div>
								</div>

							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">To Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="toDate">
										<ng-bs3-datepicker data-ng-model="stack.toDate" id="toDate"
											name="toDate" friendly-name="Invoice Date" />
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Stack Invoice No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="invoice_no" ng-model="stack.invoice_no" maxlength="50">
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="getList()">
											<i class="fa fa-search"></i> Search
										</button>
										</button>

										<button class="btn btn-primary" type="button"
											data-ng-click="exportExcel()">
											<span class="fa fa-file-excel-o"> Export Excel</span> <a
												id="containerExport" stype="display:none"
												href="filePath/StackRebillReport.xls"
												download="StackRebillReport.xls"></a>


										</button>

										<div class="excel"></div>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="panel-body float-left padding-0"
					st-table="summaryReportList" st-safe-src="rowCollection"
					style="width: 100%">

					<div class="table-responsive ">
						<table
							class="table table-striped table-bordered table-hover dataTable no-footer"
							width="100%" role="grid">

							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_5 text-center" st-sort="stack_usage_id">Stack
										Usage Id</th>
									<th class="width_5 text-center" st-sort="invoice_no">Stack
										Invoice</th>
									<th class="width_5 text-center" st-sort="customId">Rebill
										Stack Invoice</th>
									<th class="width_5 text-center" st-sort="pol">POL</th>
									<th class="width_5 text-center" st-sort="pod">POD</th>

									<th class="width_5 text-center" st-sort="fpod">FPOD</th>
									<th class="width_5 text-center" st-sort="cust">Customer</th>
									<th class="width_10 text-center" st-sort="creditnote_no">CreditNoteNo.</th>
									<th class="width_10 text-center" st-sort="cn_bc">CN BC
										Amount</th>

									<th class="width_10 text-center" st-sort="cn_tc">CN TC
										Amount</th>


<!-- 									<th class="width_20 text-center" st-sort="invoice_no">InvoiceNo.</th> -->
									<th class="width_20 text-center" st-sort="inv_bc">Invoice
										BC Amount</th>
									<th class="width_20 text-center" st-sort="inv_tc">Invoice
										TC Amount</th>
									<th class="width_20 text-center">Rebill Amount</th>

								</tr>
							</thead>

							<tbody class="dataTables-Main-Body">

								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-init="$rowIndex = $index"
									ng-repeat="reportObj in summaryReportList">
									<td class="width_20  text-center">{{reportObj.stack_usage_id}}</td>
									<td class="width_20  text-center">{{reportObj.invoice_no}}</td>
									<td class="width_20  text-center">{{reportObj.stackInvoiceIdNew}}</td>
									<td class="width_20  text-center">{{reportObj.pol}}</td>
									<td class="width_20  text-center">{{reportObj.pod}}</td>

									<td class="width_20  text-center">{{reportObj.fpod}}</td>
									<!--  <td class="width_20  text-center">{{customComm.scontainerno}}</td> -->
									<td class="width_20  text-center" ng-if="stack.pending!=true">{{reportObj.cust}}</td>
									<td class="width_1 text-center">
										{{reportObj.creditnote_no}}</td>
									<td class="width_1 text-center">{{reportObj.cn_bc}}</td>
									<td class="width_1 text-center">{{reportObj.cn_tc}}</td>
<!-- 									<td class="width_1 text-center">{{reportObj.invoice_no}}</td> -->
									<td class="width_1 text-center">{{reportObj.inv_bc}}</td>
									<td class="width_1 text-center">{{reportObj.inv_tc}}</td>
									<td class="width_1 text-center">{{reportObj.rebill_amount}}</td>
<!-- 									<td class=" td-actions text-center"><span> <i -->
<!-- 											class="fa fa-plus-circle blue" -->
<!-- 											data-ng-click="saveRemarks(reportObj)"></i> -->
<!-- 									</span></td> -->
								</tr>

							</tbody>
						</table>
					</div>
					<footer class="panel-footer">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</form>
		</div>

	</div>
</div>
<script type="text/ng-template" id="bookingsummary">

<div class="modal-header"> Booking Summary Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in lBookingSummary" ng-init="$rowIndex = $index" ng-if="lBookingSummary.length > 0">
		      <tr>
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lBookingSummary.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>