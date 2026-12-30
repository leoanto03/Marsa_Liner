<style>
.bgactive {
    background-color:lightblue; 
}
</style>


<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <th class="sorting" st-sort="jvNumber">JV Draft Number</th>
       <th class="sorting" st-sort="voucherDate">Date</th>
       <th class="sorting" st-sort="narration">Narration</th>
       <th class="sorting text-right" st-sort="bcDebit">BC Amount</th>
       <th class="sorting text-right" st-sort="tcDebit">TC Amount</th>
       <th class="sorting" st-sort="createdName">Created By</th>
       <th class="sorting" st-sort="dataOfIssue1">Created Dt</th>
        <th class="sorting" st-sort="fileList">Attachments</th>
       <th class="">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <td cs-select="objTranslationItem" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')"></td>
       <td cs-select="objTranslationItem" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'"></td>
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

       <td class="text-right" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.bcDebit | number:2}}</td>
       <td class="text-right" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.bcDebit | number:2}}</td>

       <td class="text-right" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.tcDebit | number:2}}</td>
       <td class="text-right" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.tcDebit | number:2}}</td>

       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.createdName}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.createdName}}</td>
       
       <td ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">{{objTranslationItem.dataOfIssue1}}</td>
       <td data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">{{objTranslationItem.dataOfIssue1}}</td>
       
       <td>
		 <div class="" ng-repeat="($index,filelist) in objTranslationItem.fileList">
			<a id="tbnewExport{{$index}}" style="display: none"
				href="quotationfilePath/{{objTranslationItem.jvDraftNumber}}/{{filelist.filename}}"
				  download="{{filelist.filename}}"></a> {{$index+1}} )
			<a href="quotationfilePath/{{objTranslationItem.jvDraftNumber}}/{{filelist.filename}}"
				  download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
	   </td>
       
       <td class="td-actions text-center" ng-if = " (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='YES') || (objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='NO') || (objTranslationItem.fileexist==true && objTranslationItem.uploadflag=='NO')">
       
        <i class="fa  fa-pencil text-success text" data-ng-click="editedJournalVoucher(objTranslationItem.jvDraftNumber,$index)"></i>
    
        <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.jvDraftNumber,$index)" ></i>

       </td>
       
       <td class="td-actions text-center" data-ng-class="{bgactive:objTranslationItem.fileexist==false}" ng-if = "objTranslationItem.fileexist==false && objTranslationItem.uploadflag=='YES'">
       
        <i class="fa  fa-pencil text-success text" data-ng-click="editedJournalVoucher(objTranslationItem.jvDraftNumber,$index)"></i>
    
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

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadPIFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a href="assets/docs/JOURNAL_VOUCHER_UPLOAD.xlsx" class="control-label">Download sample excel file</a>
 <button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>