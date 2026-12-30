<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.remarks-td{
	  padding: 0px 0px !important;
}
.input-remarks{
	height: 28px !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
    <form name="bankReconcilationForm" class="form-horizontal" >
    <div class="row book-widget-row">


		<div class="col-sm-12">
			<fieldset>
				<div class="col-md-4">
					<div class="form-group">
    							<label for="inputPassword" class="control-label col-md-5">From Date<span style="color: red;">*</span></label>
  							<div class="col-md-7">
 									<div class="input-group input-append date" id="from_date">
					          <input type="text" class="form-control input-sm" name="fromdate" id="fromdate" 
					          ng-model="bankReconcile.fromDate" placeholder='dd/mm/yyyy'/>
					          <span class="input-group-addon add-on">
					           <span class="glyphicon glyphicon-calendar"></span>
					          </span>
					        </div>   									
  							</div>
       				</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
    							<label for="inputPassword" class="control-label col-md-5">To Date<span style="color: red;">*</span></label>
  							<div class="col-md-7">
 									<div class="input-group input-append date" id="to_date">
					          <input type="text" class="form-control input-sm" name="todate" id="todate" 
					          ng-model="bankReconcile.toDate" placeholder='dd/mm/yyyy'/>
					          <span class="input-group-addon add-on">
					           <span class="glyphicon glyphicon-calendar"></span>
					          </span>
					        </div>   									
  							</div>
       				</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Bank</label>
						<div class="col-md-7">
							<!-- <select class="form-control input-sm input-sm" id="bankcode" name="bankcode"
								ng-model="bankReconcile.bankCode"
								data-ng-options="r.bankCode as r.bankName for r in BankList">
								<option value="" selected="selected">Select</option>
							</select> -->
							<selectivity list="BankList" property="bankReconcile.bankCode"
							id="bankcode" name="bankcode"></selectivity>
						</div>
					</div>
				</div>
			</fieldset>
		</div>
	</div>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<!-- <input type="file" class="form-control btn-primary" name="excelfile" ng-model="excelfile" accept=".xls,.xlsx,.xlsm" />
           			<button class="btn btn-primary" type="button" onclick="angular.element(excelfile).scope().uploadFile(excelfile)" >Upload Statement</button> -->
           			 <security:authorize access="hasRole('${form_code}_${upload}')">
           			<button class="btn btn-primary" type="button" ng-click="openFileModal()" >Upload Statement</button> </security:authorize>
					<security:authorize access="hasRole('${form_code}_${view}')"><button class="btn btn-success" type="button" ng-click="getUploadedStatements()">Uploaded Statements</button></security:authorize>
					<security:authorize access="hasRole('${form_code}_${view}')"><button class="btn btn-info" type="button" ng-click="getDiffernceList()">Show Differences</button></security:authorize>
					<security:authorize access="hasRole('${form_code}_${view}')"><button class="btn btn-danger" ng-click="getReconcileList()" type="button">Show Reconciled Records</button></security:authorize>
					<security:authorize access="hasRole('${form_code}_${view}')"><button class="btn btn-danger" ng-click="getReconcileListdraft()" type="button">Show Draft Records</button></security:authorize>
				</div>
			</div>
		</div>
	</form>
  </div>
  
  <div class="panel-body float-left padding-0">
   <div class="table-responsive" >

   <%-- Uploaded Statements table (shown when "Uploaded Statements" button is clicked) --%>
   <table ng-if="isUploadedList" id="dt_uploaded" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="sorting width_5">#</th>
       <th class="sorting width_12">Date</th>
       <th class="sorting width_30">Narration</th>
       <th class="sorting width_18">Ref./Cheque No.</th>
       <th class="sorting width_12">Withdrawal (Dr)</th>
       <th class="sorting width_12">Deposit (Cr)</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objTranslationItem) in rowCollection">
       <td><span ng-bind="$index + 1"></span></td>
       <td style="background-color: lightyellow">
        <span tooltip="{{objTranslationItem.bank_date}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_date"></span>
       </td>
       <td>
        <span tooltip="{{objTranslationItem.bank_narration}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_narration"></span>
       </td>
       <td style="background-color: lightyellow">
        <span tooltip="{{objTranslationItem.bank_cheque_no}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_cheque_no"></span>
       </td>
       <td style="background-color: lightsalmon; text-align: right;">
        <span tooltip="{{objTranslationItem.bank_debit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_debit_amt"></span>
       </td>
       <td style="background-color: lightgreen; text-align: right;">
        <span tooltip="{{objTranslationItem.bank_credit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_credit_amt"></span>
       </td>
      </tr>
     </tbody>
    </table>

   <%-- Reconciliation table (shown for Show Differences / Show Reconciled / Show Draft) --%>
   <div ng-if="!isUploadedList">
   <table class="table table-striped table-bordered table-hover dataTable no-footer">
   	<thead class="dataTables-Main-Head">
   		<tr role="row">
     	  <th class="width_52" >Book Statement</th>
     	   <th class="	width_47" >Bank Statement</th>
     	</tr>
   	</thead>
   </table>
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" ng-if="!isReconcileList" ng-model="selectAll" id="selectAllRows" ng-change="selectAllrows(selectAll)"><i></i></label></th>
       <th class="sorting width_9" >Trans No</th>
       <th class="sorting width_14" >Cheque No.</th>
       <th class="sorting width_9">Cheque Dt</th>
       <th class="sorting width_9" >Dr Amount</th>
       <th class="sorting width_9" >Cr Amount</th>
       <th class="sorting width_14" >Cheque No.</th>
       <th class="sorting width_9" >Date</th>
       <th class="sorting width_9" >With drawl</th>
       <th class="sorting width_9" >Deposits</th>
       <th class="sorting width_20" >Remarks</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objTranslationItem) in rowCollection">
       <td><label class="i-checks m-b-none"> <input type="checkbox" ng-if="!isReconcileList" ng-model="objTranslationItem.select" id="select{{trIndex}}"><i></i></label></td>
       <td>
         <span tooltip="{{objTranslationItem.transaction_no}}" class="tool-tip-span" ng-bind="objTranslationItem.transaction_no"></span>
       </td>
        <td style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.book_cheque_no}}" class="tool-tip-span" ng-bind="objTranslationItem.book_cheque_no"></span>
       </td>
       <td style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.book_cheque_date}}" class="tool-tip-span" ng-bind="objTranslationItem.book_cheque_date"></span>
       </td>
       <td style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.book_debit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.book_debit_amt"></span>
       </td>
       <td style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.book_credit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.book_credit_amt"></span>
       </td>
       <td style="background-color: orange">
        <span tooltip="{{objTranslationItem.bank_cheque_no}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_cheque_no"></span>
       </td>
       <td style="background-color: orange">
        <span tooltip="{{objTranslationItem.bank_date}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_date"></span>
       </td>
       <td style="background-color: orange">
        <span tooltip="{{objTranslationItem.bank_debit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_debit_amt"></span>
       </td>
        <td style="background-color: orange">
        <span tooltip="{{objTranslationItem.bank_credit_amt}}" class="tool-tip-span" ng-bind="objTranslationItem.bank_credit_amt"></span>
       </td>
        <td ng-if="!isReconcileList" class="remarks-td">
         <input type="text" class="form-control input-sm input-remarks" name="remarks{{trIndex}}" id="remarks{{trIndex}}"   ng-model="objTranslationItem.remarks" />
       </td>
       <td ng-if="isReconcileList" >
        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span"  ng-if="isReconcileList" ng-bind="objTranslationItem.remarks"></span>
        </td>
      </tr>
     </tbody>
    </table>
   </div>
   </div>
  
  <%-- <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer> --%>
   <div class="form-actions" ng-if="!isUploadedList">
			<div class="row">
				<div class="col-md-12">
					<security:authorize access="hasRole('${form_code}_${add}')">
   					<button class="btn btn-danger" ng-click="reconcileRecords(rowCollection)" ng-if="!isReconcileList" type="button">Reconcile</button>
   					</security:authorize>
   					<security:authorize access="hasRole('${form_code}_${add}')">
   					<button class="btn btn-danger" ng-click="reconcileRecordsDraft(rowCollection)" ng-if="!isReconcileList" type="button">Reconcile To Draft</button>
   					</security:authorize>
   					</div>

   			   </div>
   			   
   			   </div>
  </div>
 </div>
</div>
 <script type="text/ng-template" id="fileModal">

<div class="modal-header">
    <h4 class="modal-title">File Upload</h4>
</div>

<div class="alert alert-warning" style="margin:15px;">
    <strong>Important:</strong>
    <ul style="margin-top:8px; margin-bottom:0;">
        <li>Enter the Cheque No. exactly as it appears on the system voucher. A mismatch will not appear on the reconciliation page.</li>
        <li>Upload all transactions for the month in a single file. A second upload for the same month is not allowed by the system.</li>
    </ul>
</div>

<div class="row" style="padding:0 15px 15px 15px;">
    <div class="col-md-12">
        <input type="file"
               class="form-control"
               name="excelfile"
               onchange="angular.element(this).scope().uploadFile(this)"
               accept=".xls,.xlsx,.xlsm" />
    </div>
</div>
<div class="modal-footer">
	<a href="assets/docs/BANK_STATEMENT_UPLOAD.xlsx" class="control-label">Download sample excel file</a>
	<button class="btn btn-info" type="button" ng-click="uploadBankStatement()">OK</button>
	<button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>