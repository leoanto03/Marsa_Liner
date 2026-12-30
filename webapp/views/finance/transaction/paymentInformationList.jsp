<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F0257_S')" var="isSearch" />
<security:authorize access="hasRole('F0257_A')" var="isAdd" />
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list"   st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 font-bold">
   <div class="col-sm-3 col-md-9 padding-right-0 padding-left-0 header-with-breadcrumb">
  <!--   <state-breadcrumbs></state-breadcrumbs> -->
   </div>
   <%@include file="/views/layout/panel-header.jsp"%> 
  </div>
  <div class="panel-body padding-0">
  <div class="panel panel-default">
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-5 col-md-5 col-lg-5">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Company</label>
							<div class="col-md-6">
				<selectivity  list="companyList" property="paymentInformation.companyCode" id="companyCode"></selectivity>
							</div>
						</div>									
					</fieldset>
						</div>	
						<div class="col-sm-5 col-md-5 col-lg-5">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Status</label>
							<div class="col-md-6">
				<selectivity  list="statusList" property="paymentInformation.status" id="status"></selectivity>
							</div>
						</div>									
					</fieldset>
						</div>		
						</div>
						
		</div>
		
		
 		<div align="center">
			<div class=" panel-body">
				<div class="col-md-12 ">
					<button class="btn btn-success" type="button"
						data-ng-click="search(paymentInformation);">
						<i class="fa fa-search"></i> Search
					</button>			
		 <button class="btn btn-danger" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button>
				</div>
			</div>
		</div> 
	</div>
  
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
     <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
            
       <th class="sorting width_10" st-sort="paymentInformationNo">Payment Order No</th>
       <th class="sorting width_10" st-sort="paymentInformationDate">Date</th>
       <th class="sorting width_10" st-sort="companyName">Company</th>
       <th class="sorting width_10" st-sort="supplierName">Supplier</th>
       <th class="sorting width_10" st-sort="totalBC">Total BC Amount</th>
       <th class="sorting width_10" st-sort="totalTC">Total TC Amount</th>
       
       <th class="sorting width_10" st-sort="status">Status</th>
       <th class="sorting width_5" >Actions</th>
     </tr>
     <tr>
      <th>
      </th>
      <th>
         <input st-search="paymentInformationNo" placeholder="Payment Order No" class="input-sm form-control" type="search" />
        </th>
         <th>
         <input st-search="paymentInformationDate" placeholder="Date" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="companyName" placeholder="Company" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="supplierName" placeholder="Supplier" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="totalBC" placeholder="totalBC" class="input-sm form-control" type="search" />
        </th>
         <th>
         <input st-search="totalBC" placeholder="totalTC" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="statusName" placeholder="Status" class="input-sm form-control" type="search" />
        </th>
         
        <th></th>
      </tr>
      </thead>
    <tbody class="dataTables-Main-Body" ng-repeat="(trIndex,objPaymentInformation) in displayedCollection" >
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"    >
       <%-- No checkbox for a draft-raised POR: the batch Approve/Reject must not reach it. --%>
       <td ><label class="i-checks m-b-none" ng-if="!objPaymentInformation.draftNo"> <input type="checkbox"  ng-model="objPaymentInformation.select" id="select{{trIndex}}" ng-change="checkApproved(objPaymentInformation)"><i></i></label></td>
       <td class="width_10">
       	 <a href="#/transaction/paymentOrderView/{{objPaymentInformation.paymentInformationNo}}">
         <span tooltip="{{objPaymentInformation.paymentInformationNo}}" class="tool-tip-span" ng-bind="objPaymentInformation.paymentInformationNo">
         </span></a>
       </td>
       <td class="width_10" ng-bind="objPaymentInformation.paymentInformationDate"></td>
       <td class="width_10">
        <span tooltip="{{objPaymentInformation.companyName" class="tool-tip-span text-wrap" ng-bind="objPaymentInformation.companyName"></span>
       </td>
        <td class="width_20">
        <span tooltip="{{objPaymentInformation.supplierName}}" class="tool-tip-span text-wrap" ng-bind="objPaymentInformation.supplierName"></span>
       </td>
        <td class="width_20">
        <span tooltip="{{objPaymentInformation.totalBC}}" class="tool-tip-span text-wrap" ng-bind="objPaymentInformation.totalBC  | number:2"></span>
       </td>
        <td class="width_20">
        <span tooltip="{{objPaymentInformation.totalTC}}" class="tool-tip-span text-wrap" ng-bind="objPaymentInformation.totalTC  | number:2"></span>
       </td>
        <td class="width_10" ng-if="objPaymentInformation.statusName == 'Rejected'">
        <span class="tool-tip-span text-wrap" >Rejected</span>
       </td>
       <%--
         A payment order raised from a Cash / Bank Payment draft is not approvable here: it
         is approved automatically when that payment clears its own final approval. Shown
         read-only with its source draft so nobody waits on an approval that will not come
         from this screen.
       --%>
       <td class="width_10" ng-if="objPaymentInformation.draftNo && (objPaymentInformation.approvedBy == null || objPaymentInformation.approvedBy =='') && objPaymentInformation.statusName != 'Rejected'">
        <span class="tool-tip-span text-wrap text-info"
              tooltip="Approved automatically once the Cash/Bank Payment is finally approved">
         POR Created From Draft Payment ({{objPaymentInformation.draftNo}}) &ndash;
         cannot be approved here, it will auto approve once the payment is approved
        </span>
       </td>
       <td class="width_10" ng-if="!objPaymentInformation.draftNo && (objPaymentInformation.statusName != 'Rejected') && (objPaymentInformation.approvedBy == null || objPaymentInformation.approvedBy =='')">
        <span class="tool-tip-span text-wrap" >Pending</span>
       </td>
       <td class="width_10" ng-if="objPaymentInformation.approvedBy != null && objPaymentInformation.approvedBy !='' && objPaymentInformation.statusName != 'Rejected' ">
        <span class="tool-tip-span text-wrap" >Approved</span>
       </td>
       
        <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span ng-if="(objPaymentInformation.statusName != 'Rejected') && (objPaymentInformation.approvedBy == null || objPaymentInformation.approvedBy =='')">
         <i class="fa fa-pencil text-success text" data-ng-click="edit(objPaymentInformation)" tooltip="Edit">
         </i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span class ="padding-left-10" ng-if="(objPaymentInformation.statusName != 'Rejected') && (objPaymentInformation.approvedBy == null || objPaymentInformation.approvedBy =='')">
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deletePO(objPaymentInformation)" tooltip="Delete"></i>
        </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    <div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					 <security:authorize access="hasRole('${form_code}_${approve}')">
   					<button class="btn btn-success" ng-click="approvePaymentInformation(displayedCollection)"  type="button" ng-if="userId == 'M001' || userId == 'E671' || userId == 'E108' || userId == 'E437'">Approve</button>
   	 
   					<button class="btn btn-danger" ng-click="rejectPaymentInformation(displayedCollection)"  type="button" ng-if="userId == 'M001' || userId == 'E671' || userId == 'E108' || userId == 'E437'">Reject</button>
   					</security:authorize>
   	</div>
   	</div></div>
   </footer>
  
  <!-- end widget content -->
 </div>
</div>
 <script type="text/ng-template" id="PaymentOrderDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>