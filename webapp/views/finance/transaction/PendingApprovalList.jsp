<style>
.bgactive {
    background-color:lightblue; 
}
</style>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
  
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
  	
   <input type="hidden" value="${form_code}" id="form_code_id">
   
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
								<selectivity  list="companyList" ng-model="pendingAcctData.companyCode" property="pendingAcctData.companyCode" 
								id="company_id" object="company" name="company_id"></selectivity>
							</div>						
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-9 col-lg-9 ">
						<button class="btn btn-primary" type="button"
							data-ng-click="getJVListUtil();">Pending List</button>	
							<button class="btn btn-primary" type="button" ng-disabled="usercheck"
							data-ng-click="onSubmitpopup(displayedCollection);">Approve</button>				
				</div> 
			</div>
		</div>
	</div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <th class="sorting" st-sort="jvNumber">JV Draft Number</th>
       <th class="sorting" st-sort="voucherDate">Date</th>
       <th class="sorting" st-sort="narration">Narration</th>
       <th class="sorting" st-sort="createdby">Created By</th>
       <th class="sorting" st-sort="dataOfIssue1">Created Dt</th>
       <th class="sorting" st-sort="fileList">Attachments</th>
       <th class="">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <!-- <td cs-select="objTranslationItem" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') "></td>
       <td cs-select="objTranslationItem" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'"></td> -->
       
       <td class="" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">
	     <label class="i-checks m-b-none">
	       <input type="checkbox" ng-model="objTranslationItem.isSelected" id="isSelected{{trIndex}}" ng-click="selectOne($index,displayedCollection)">
	        <i></i></label>
	    </td>
	        
	    <td class="" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">
	     <label class="i-checks m-b-none">
	       <input type="checkbox" ng-model="objTranslationItem.select" id="select{{trIndex}}" ng-click="selectOne($index,displayedCollection)">
	        <i></i></label>
	    </td>  
<!--        <td>{{objTranslationItem.jvNumber}}</td> -->
<!--        <td>  <span ng-if="objTranslationItem.urIsView=='t'"><a ng-click="view(objTranslationItem.jvNumber)"> 
		             <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span font-blue">{{objTranslationItem.jvNumber}}</span>
		         </a></span>
		      <span ng-if="objTranslationItem.urIsView=='f'">
		      <span tooltip="{{objTranslationItem.jvNumber}}" class="tool-tip-span">{{objTranslationItem.jvNumber}}</span>
		      </span>   
		         
		         
       </td> -->
         <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.jvDraftNumber}}</td>
         <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.jvDraftNumber}}</td>
         
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.dataOfIssue}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.dataOfIssue}}</td>
       
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">
        <span tooltip="{{objTranslationItem.narration}}">{{objTranslationItem.narration}}</span>
       </td>
       
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">
        <span tooltip="{{objTranslationItem.narration}}">{{objTranslationItem.narration}}</span>
       </td>
       
        <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.createdName}}</td>
        <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.createdName}}</td>
        
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.dataOfIssue1}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.dataOfIssue1}}</td>
       
       <td ng-if="objTranslationItem.fileList.length>0"> 
		 <div class="" ng-repeat="($index,filelist) in objTranslationItem.fileList">
			<a id="tbnewExport{{$index}}" style="display: none"
				href="quotationfilePath/{{objTranslationItem.jvDraftNumber}}/{{filelist.filename}}"
				  download="{{filelist.filename}}"></a> {{$index+1}} )
			<a href="quotationfilePath/{{objTranslationItem.jvDraftNumber}}/{{filelist.filename}}"
				  download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
	   </td>
	   
	   <td ng-if="!objTranslationItem.fileList" style="text-align: center;">
  <i class="fa fa-upload" 
     style="cursor: pointer; font-size: 18px;"
     data-ng-click="fileUpload(objTranslationItem.jvDraftNumber)"></i>
       </td>
	  
	  <td class="td-actions text-center" ng-if = "user!=objTranslationItem.createdName">
       
        <i class="fa  fa-eye text-success text" data-ng-click="PendingJournalVoucher(objTranslationItem.jvDraftNumber,$index)" ></i>
         <span ng-if="objTranslationItem.urIsDelete=='t'">
    
        <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.jvDraftNumber,$index)" ></i>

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
			<div class="col-md-12">
				<button class="btn btn-success" ng-click="backToList()" type="button">Back To List</button>
		   	</div>
		</div>
   	</div>
  </div>
 </div>
</div>

	

	<script type="text/ng-template" id="fileModal">
  <div class="modal-header">
    File Upload
  </div>

  <div class="modal-body">
    <div class="row">
      <div class="col-lg-12">

        <!-- File Upload Input -->
        <div class="form-group">
          <div class="input-group" style="width: 80%;">
            <input
              type="file"
              class="form-control input-sm"
              name="excelfile"
              ng-model="excelfile"
              form-name="journalVoucherForm"
              onchange="angular.element(this).scope().uploadFile(this)"
            />
            <span class="input-group-btn">
              <button
                class="btn btn-info input-sm"
                type="button"
                ng-disabled="journalVoucher.addblock"
                ng-click="adduploadfiles()"
                data-toggle="tooltip"
                title="Add File"
                form-name="journalVoucherForm"
              >
                <i class="fa fa-plus"></i>
              </button>
            </span>
          </div>
        </div>

        <!-- Uploaded Files List -->
        <div
          ng-repeat="(tIndex, filelist) in journalVoucher.files"
          class="mt-2"
          style="margin-top: 10px;"
        >
          <div ng-if="filelist.invoiceno == ''">
            {{ tIndex + 1 }}) 
            <a style="color: green;">{{ filelist.filename }}</a>

            <button
              class="btn btn-default btn-sm"
              type="button"
              ng-click="deleteuploadfiles(filelist.filename)"
              data-toggle="tooltip"
              title="Delete File"
            >
              <i class="fa fa-trash"></i>
            </button>
          </div>
        </div>

      </div>
    </div>
  </div>

  <div class="modal-footer text-right">
    <button class="btn btn-info" type="button" ng-click="upload()">OK</button>
    <button class="btn btn-danger" type="button" ng-click="close()">Cancel</button>
  </div>
</script>
	
 
 <script type="text/ng-template" id="PurchaseapprovalPendingListPg">  
 
<div class="wrapper-md" style="height:220px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Journal Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<ng-bs3-datepicker date-format="DD/MM/YYYY" ng-model="journalVoucher.jvDate" 
		        			property="journalVoucher.jvDate" id="jvDate"/>
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="pendingApproveOK()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialogOK()">Cancel</button> 
<br><br>
<div class="" style="font-size: 14px;padding: 0;color:red;">
<b>In the popup, the default date shown is the DRAFT JV DATE. Users can change this date to generate the JV and post to GL accordingly.<b>
 </div>           
          </div>
        </div>
       </div>
  </div>
 </div>




  </script>