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
								<selectivity  list="companyList" ng-model="creditnotePendingAcctData.companyCode" property="creditnotePendingAcctData.companyCode" 
								id="company_id" object="company" name="company_id"></selectivity>
							</div>						
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-9 col-lg-9 ">
						<button class="btn btn-primary" type="button"
							data-ng-click="getCreditNoteListUtil();">Pending List</button>	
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
	              <!-- <th class="width_1"> <input class="tool-tip-span" type="checkbox" ng-model="selectedAll" ng-change="checkAll(displayedCollection,selectedAll)" /></th> -->
           <th></th>
	       <th class="sorting" st-sort="puchaseInvoiceNo"> Draft Invoice No</th>
	       <th class="sorting" st-sort="puchaseInvoiceDate">Date</th>
	       <th class="sorting" st-sort="supplier">Supplier</th>
	       <th class="sorting" st-sort="description">Description</th>
	       <th class="sorting" st-sort="description">TC Amount</th>
	       <th class="sorting" st-sort="description">BC Amount</th>
	       <th class="sorting" st-sort="createdName">Created By</th>
	       <th class="sorting" st-sort="createdDt">Created Dt</th>
	       <th class="sorting  width_10" st-sort="fileList">Attachments</th>
	       <th class="text-center">Action</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objPuInvHdrLstBean in displayedCollection">
	       <td class="">
	        <label class="i-checks m-b-none" ng-if = "userDetails.username!=objPuInvHdrLstBean.createdName">
	          <input type="checkbox" ng-model="objPuInvHdrLstBean.select" id="select{{trIndex}}" ng-click="selectOne($index,displayedCollection)" >
	         <i></i>
	        </label>
	        <td class="sorting "><a ng-click="PendingView(objPuInvHdrLstBean.purchaseDraftNo)">
		             <span tooltip="{{objPuInvHdrLstBean.purchaseDraftNo}}" class="tool-tip-span font-blue">{{objPuInvHdrLstBean.purchaseDraftNo}}</span>
		         </a></td>
	       <td class="sorting ">{{objPuInvHdrLstBean.puchaseInvoiceDate}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.supplier}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.description}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.tcTotal  | number:3}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.bcTotal  | number:3}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.createdName}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.createdDt}}</td>
	       
	       <td ng-if = "objPuInvHdrLstBean.claimid=='NO'">
			<div class="" ng-repeat="($index,filelist) in objPuInvHdrLstBean.fileList">
				<a id="tbnewExport{{$index}}" style="display: none"
					href="quotationfilePath/{{objPuInvHdrLstBean.purchaseDraftNo}}/{{filelist.filename}}"
						download="{{filelist.filename}}"></a> {{$index+1}} )
					<a href="quotationfilePath/{{objPuInvHdrLstBean.purchaseDraftNo}}/{{filelist.filename}}"
						download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
			</td>
			
			<td ng-if = "objPuInvHdrLstBean.claimid=='YES'">
			<div class="" ng-repeat="($index,filelist) in objPuInvHdrLstBean.fileList">
				<a id="tbnewExport{{$index}}" style="display: none"
					href="filePath/{{objPuInvHdrLstBean.agentCorrectionId}}/{{filelist.filename}}"
						download="{{filelist.filename}}"></a> {{$index+1}} )
					<a href="filePath/{{objPuInvHdrLstBean.agentCorrectionId}}/{{filelist.filename}}"
						download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
			</td>
			
	        <td class=" td-actions text-center">
	          <i class="fa  fa-eye text-success text" data-ng-click="PendingView(objPuInvHdrLstBean.purchaseDraftNo,$index)"  ng-if = "userDetails.username!=objPuInvHdrLstBean.createdName"></i>
	         <span ng-if="objPuInvHdrLstBean.urIsDelete=='t'">
	          <i class="fa fa-trash-o text-danger-dker text"
               data-ng-click="deleteRow(objPuInvHdrLstBean.purchaseDraftNo,$index)"></i>
	         </span>
	       </td>
	      
	      </tr>
	     </tbody>
	    </table> 
   </div>
   <footer class="panel-footer">
		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   <div class="form-actions">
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
	</div>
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


<script type="text/ng-template" id="approvePINDRAFTList">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approvedDate" id="approvedDate"
				ng-model="purchaseInvoiceData.puchaseInvoiceDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="confirmDialog()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>
  
  
  

	<script type="text/ng-template" id="PurchaseapprovalPendingListPg">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<ng-bs3-datepicker date-format="DD/MM/YYYY" ng-model="purchaseInvoiceData.approveDate" 
		        			property="purchaseInvoiceData.approveDate" id="approvedDate"  />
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