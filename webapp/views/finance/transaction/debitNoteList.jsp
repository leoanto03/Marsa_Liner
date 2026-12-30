<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%@include file="/views/layout/panel-header.jsp"%>
   <div class="panel panel-default">
		<!-- 		<div class="panel-heading font-bold">Invoice View</div>
 -->
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Vessel</label>
							<div class="col-md-6">
								<selectivity list="vesselList"
									property="debitNoteinvoice.vesselid" id="vesselid"
									object="vesselObj"></selectivity>
							</div>
						</div>

						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pol</label>
							<div class="col-md-6">
								<selectivity list="portList" property="debitNoteinvoice.pol"
									id="pol"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">Debit note No</label>
							<div class="col-md-6 inputGroupContainer">
								<input type="text" data-ng-model="debitNoteinvoice.invoiceNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
							</div>
						<!-- 	<div class="col-md-6">
     <div id="invoiceNo" class="selectivity-input example-input selectivity-slot invoiceNo" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="invoiceNo"></div>  
  
    
      
         
        </div> -->
						</div>
						

					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6">
								<selectivity list="voyageList"
									property="debitNoteinvoice.voyageCode" id="voyageCode"></selectivity>
							</div>
						</div>

						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pod</label>
							<div class="col-md-6">
								<selectivity list="portList" property="debitNoteinvoice.pod"
									id="pod"></selectivity>
							</div>
						</div>



					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">


					<div class="form-group">
						<label class="col-md-5 control-label">Payer</label>
						<div class="col-md-6">
							<selectivity list="payerList" property="debitNoteinvoice.payerCode"
								id="payerCode"></selectivity>
						</div>
					</div>

					<div class="form-group">
						<label class="col-md-5 control-label">Customer</label>
						<div class="col-md-6">
							<selectivity list="customerList"
								property="debitNoteinvoice.mloCode" id="mloCode"></selectivity>
						</div>
					</div>

				</div>
			</div>
		</div>
		<div align="center">
			<div class="row panel-body">

				<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchDebitNoteDtl();">
							<i class="fa fa-search"></i> Search
						</button>

						<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>


						<button class="btn btn-primary" type="button"
							data-ng-click="bulkPrint(rowCollection);">Bulk Print</button>
						<!-- <button id="exportXl" class="btn btn-primary"
							data-ng-click="excelNew(generalinvoice);" type="button">
							<i class="fa fa-print"></i> Export Excel
						</button> -->


						<!-- 
						 		<button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" ng-click="sendEDI();"  type="button">
        <i class="fa"></i>
        Send EDI
       </button>		 -->
					</security:authorize>
				</div>
			</div>
		</div>
	</div>	 
	
	<div style="font-size: 14px; padding: 0; color: red;">
			<span> &nbsp;&nbsp;&nbsp; * By default, the list displays only the records for the CURRENT YEAR  records. use Search button for old Records
			</span><br> <br>
		</div>	
	 	
   <input type="hidden" value="${form_code}" id="form_code_id">
  </div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
     <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>

       <th class="sorting width_10" st-sort="debitNoteNo">Dr Code</th>
       <th class="sorting width_10" st-sort="debitNoteDate1">Date</th>
       <th class="sorting width_10" st-sort="mloName">Account Head</th>
       <th class="sorting width_10" st-sort="invoiceNo">Inv No</th>
       <th class="sorting width_15" st-sort="location">Location</th>
       <th class="sorting width_10" st-sort="companyName">Company</th>
       <th class="sorting width_10 text-wrap" st-sort="amount">TC Amount</th>
       <th class="sorting width_10 text-wrap text-wrap-amtusd" st-sort="amountUSD">BC Amount</th>
       <th class="sorting width_10" st-sort="users">Users</th>
       <th class= "width_15" >Action</th>
      </tr>
      </thead>

     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objDebitNoteItem in displayedCollection">
       <!-- <td class="width_1" cs-select="objDebitNoteItem"></td> -->
          <td class="width_1 text-center"><label class="i-checks m-b-none">
	          <input type="checkbox" name="selectedTypes[]"  ng-model="objDebitNoteItem .check">
	          <i></i>
	          </label>
	          </td>
		<!--<td class="width_10" ng-bind="objDebitNoteItem.debitNoteNo"></td> -->
       <td><span ng-if="objDebitNoteItem.urIsView=='t'">
	     	<a ng-click="view(objDebitNoteItem.debitNoteNo)">
	             <span tooltip="{{objDebitNoteItem.debitNoteNo}}" class="tool-tip-span font-blue" ng-bind="objDebitNoteItem.debitNoteNo"></span>
	        </a></span>
	        <span ng-if="objDebitNoteItem.urIsView=='f'">
	        	<span tooltip="{{objDebitNoteItem.debitNoteNo}}" class="tool-tip-span" ng-bind="objDebitNoteItem.debitNoteNo"></span>
	        </span>
       </td>
       <td class="width_10" ng-bind="objDebitNoteItem.debitNoteDate"></td>
       <td class="width_10">
        <span tooltip="{{objDebitNoteItem.mloName}}" class="tool-tip-span text-wrap" ng-bind="objDebitNoteItem.mloName"></span>
       </td>
       <td class="width_10" ng-bind="objDebitNoteItem.invoiceNo">
       </td>
       <td class="width_15" ng-bind="objDebitNoteItem.location"></td>
       <td class="width_10">
        	<span tooltip="{{objDebitNoteItem.companyName}}" class="tool-tip-span text-wrap" ng-bind="objDebitNoteItem.companyName"></span>
       </td>
       <td class="width_10" ng-bind="objDebitNoteItem.amount | number:2"></td>
       <td class="width_10" ng-bind="objDebitNoteItem.amountUSD | number:2"></td>
        <td class="width_10" ng-bind="objDebitNoteItem.createdBy"></td>
       <td class="td-actions text-center">
	        <security:authorize access="hasRole('${form_code}_${modify}')">
		        <span ng-if="objDebitNoteItem.urIsEdit=='true'">
		         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objDebitNoteItem.debitNoteNo)" tooltip="Edit"></i>
		        </span>
	        </security:authorize>
	        
	        <security:authorize access="hasRole('${form_code}_${delete}')">
		        <span ng-if="objDebitNoteItem.urIsDelete=='true'">
		         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objDebitNoteItem.debitNoteNo,$index)" tooltip="Delete"></i>
		        </span>
	        </security:authorize>
     		<%-- <security:authorize access="hasRole('${form_code}_${print}')">   --%>
				    &nbsp;&nbsp;<span ng-click="printDebitNoteDiv(objDebitNoteItem.debitNoteNo)" 
					id="{{objDebitNoteItem.invoiceNo}}"
					class=" glyphicon glyphicon-print "
					style="cursor: pointer; color: gray;"></span>
		 	<%-- </security:authorize>  --%>
		   <security:authorize access="hasRole('${form_code}_${send_mail}')">
		 	
			   <span><i class="icon-envelope red" data-ng-click="sendDebitNoteMail(objDebitNoteItem.debitNoteNo,objDebitNoteItem.invoiceNo)"></i></span>
			</security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>
  <script type="text/ng-template" id="debitNoteMail">
<div class="modal-header"> Are you sure to send Email? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="SendConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>