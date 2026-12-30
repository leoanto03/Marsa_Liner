<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
.ngdialog {
	z-index: 0 !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
   <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-7 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" >
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
		
	  </div>
	  <div class="col-md-5 text-right padding-right-0">
	   <div class="row m-n">
	    <div class="col-md-12  p-l-0 p-r-0 ">
	     <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
  	</div><!-- /panel-heading -->
   	<input type="hidden" value="${form_code}" id="form_code_id" />
   	<div class="panel panel-default">
	   	<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-3 col-lg-3 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label"> Company
								<span style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<selectivity  list="companyList" ng-model="creditnoteAcctData.companyCode" property="creditnoteAcctData.companyCode" 
								id="company_id" object="company" name="company_id"></selectivity>
							</div>						
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-9 col-lg-9 ">
						  <button class="btn btn-primary" type="button"
							data-ng-click="pendingApprove(displayedCollection);">Approve</button>				
				</div> 
			</div>
		</div>
	</div>
  
     <div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
	     <thead class="dataTables-Main-Head">
	      <tr role="row">
	             <!--  <th class="width_1"> <input class="tool-tip-span" type="checkbox" ng-model="selectedAll" ng-change="checkAll(displayedCollection,selectedAll)" /></th> -->
<th></th>
	       <th class="sorting" st-sort="creditNoteNo"> Draft Invoice No</th>
	       <th class="sorting" st-sort="creditNoteDate">Date</th>
	       <th class="sorting" st-sort="supplier">Supplier</th>
	       <th class="sorting" st-sort="narration">Description</th>
	       <th class="sorting" st-sort="tcamount">TC Amount</th>
	       <th class="sorting" st-sort="bcamount">BC Amount</th>
	       <th class="sorting" st-sort="createdName">Created By</th>
	       <th class="sorting" st-sort="createdDt">Created Dt</th>
	       	       <th class="sorting  width_10" st-sort="fileList">Attachments</th>
	       
	       <th class="text-center">Action</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objPuCreHdrPenDraftBean in displayedCollection">
	       <td class="">
	        <label class="i-checks m-b-none" ng-if = "userDetails.username!=objPuCreHdrPenDraftBean.createdName">
	          <input  type="checkbox" ng-model="objPuCreHdrPenDraftBean.select" ng-click="selectOne($index,displayedCollection)" id="select{{trIndex}}" class = "select">
	         <i></i>
	        </label>
	        <td class="sorting "><a ng-click="PendingView(objPuCreHdrPenDraftBean.creditNoteNo)">
		             <span tooltip="{{objPuCreHdrPenDraftBean.creditNoteNo}}" class="tool-tip-span font-blue">{{objPuCreHdrPenDraftBean.creditNoteNo}}</span>
		         </a></td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.creditNoteDate}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.supplier}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.narration}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.tcAmount  | number:3}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.bcAmount  | number:3}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.createdName}}</td>
	       <td class="sorting ">{{objPuCreHdrPenDraftBean.createdDt}}</td>
	       <td>
		<div class="" ng-repeat="($index,filelist) in objPuCreHdrPenDraftBean.fileList">
				<a id="tbnewExport{{$index}}" style="display: none"
					href="quotationfilePath/{{objPuCreHdrPenDraftBean.creditNoteNo}}/{{filelist.filename}}"
						download="{{filelist.filename}}"></a> {{$index+1}} )
					<a href="quotationfilePath/{{objPuCreHdrPenDraftBean.creditNoteNo}}/{{filelist.filename}}"
						download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
			</td>
	        <td class=" td-actions text-center" >
	          <i class="fa  fa-eye text-success text" ng-if = "userDetails.username!=objPuCreHdrPenDraftBean.createdName" data-ng-click="PendingView(objPuCreHdrPenDraftBean.creditNoteNo,$index)"></i>
	         <!-- <span ng-if="objPuCreHdrPenDraftBean.urIsDelete=='t'"> -->
	          <i class="fa fa-trash-o text-danger-dker text"
               data-ng-click="deleteRow(objPuCreHdrPenDraftBean.creditNoteNo,$index)"></i>
	         <!-- </span> -->
	       </td>
	      
	      </tr>
	     </tbody>
	    </table> 
   </div>
   <footer class="panel-footer">
		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   <!-- <div class="form-actions">
	    <div class="row">
			<div class="col-sm-12 ">
				<div class="form-group pull-right">			       
			        <label class="col-md-8 control-label bold">Total BC Amt</label>
			        <div class="col-md-4">
			         	<label ng-bind="totalPendingBCAmount"></label>
			        </div>
		       </div>
			</div>
		</div>
	</div> -->
   	<div class="form-actions">
		<div class="row">
			<div class="col-md-12">
				<button class="btn btn-success" ng-click="backToList()" type="button">Back To List</button>
		   	</div>
		</div>
   	</div>
  </div>
  </div>
</div>


<script type="text/ng-template" id="PurchaseCreditNoteapprovalPendingListPg">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<ng-bs3-datepicker date-format="DD/MM/YYYY" ng-model="creditnoteAcctData.approveDate" 
		        			property="creditnoteAcctData.approveDate" id="approvedDate"  />
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="pendingApproveOK()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialogOK()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>


</script>