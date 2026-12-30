<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <input type="hidden" value="${form_code}" id="form_code_id" />
    <div class="panel panel-default">
	  <div class="panel-body float-left padding-0">
	   <div class="table-responsive ">
	    <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class="width_1">
	       </th>
	      
       <th class="sorting width_15" st-sort="">Cr Code</th>
       <th class="sorting width_10" st-sort="">Date</th>
       <th class="sorting width_10" st-sort="">Inv No</th>
       <th class="sorting width_10" st-sort="">Location</th>
       <th class="sorting width_15" st-sort="">Company</th>
       <th class="sorting width_15 text-wrap" st-sort="">Amt</th>
       <th class="sorting width_10 text-wrap text-wrap-amtusd" st-sort="">Amt USD</th>
	       <th class="sorting" st-sort="createdName">Created By</th>
	       <th class="sorting" st-sort="createdDt">Created Dt</th>
	       	       <th class="sorting  width_10" st-sort="fileList">Attachments</th>
	       
	       <th class="text-center">Action</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCreditNoteListItem in displayedCollection">
	       <td class="">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" name="post[]">
	         <i></i>
	        </label>
	        <td class="sorting ">{{objCreditNoteListItem.creditNoteCode}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.creditNoteDate}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.invoiceNo}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.location}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.company}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.creditAmount | number:3}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.creditAmountUSD | number:3}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.createdName}}</td>
	       <td class="sorting ">{{objCreditNoteListItem.createdDt}}</td>
	        <td>
			<div class="" ng-repeat="($index,filelist) in objCreditNoteListItem.fileList">
				<a id="tbnewExport{{$index}}" style="display: none"
					href="quotationfilePath/{{objCreditNoteListItem.creditNoteCode}}/{{filelist.filename}}"
						download="{{filelist.filename}}"></a> {{$index+1}} )
					<a href="quotationfilePath/{{objCreditNoteListItem.creditNoteCode}}/{{filelist.filename}}"
						download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a></div>
			</td>
	       <td class=" td-actions text-center">
	          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objCreditNoteListItem.creditNoteCode,$index)"></i>
	         <span ng-if="objCreditNoteListItem.urIsDelete=='t' || objCreditNoteListItem.createdBy == objCreditNoteListItem.loginId">
	          <i class="fa fa-trash-o text-danger-dker text"
               data-ng-click="deleteRow(objCreditNoteListItem.creditNoteCode,$index)"></i>
	         </span>
	       </td>
	      </tr>
	     </tbody>
	    </table>
	   </div>
	   
	   <div class="form-actions">
		<div class="row">
			<div class="col-md-12">
				<button class="btn btn-success" ng-click="backToList()" type="button">Back To List</button>
		   	</div>
		</div>
   	</div>
	   <footer class="panel-footer panel-footer-list">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
	  </div> <!-- /panel-body -->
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
	<button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
	<button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
