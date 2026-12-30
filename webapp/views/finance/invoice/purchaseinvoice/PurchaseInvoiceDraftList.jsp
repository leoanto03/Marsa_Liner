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
	       <th class="sorting" st-sort="purchaseDraftNo"> Draft Invoice No</th>
	       <th class="sorting" st-sort="puchaseInvoiceNo"> Purchase Invoice No</th>
	       <th class="sorting" st-sort="voyageName"> Voyage</th>
	       <th class="sorting" st-sort="puchaseInvoiceDate">Date</th>
	       <th class="sorting" st-sort="supplier">Supplier</th>
	       <th class="sorting" st-sort="description">Description</th>
	       <th class="sorting" st-sort="currency">Currency</th>
	       <th class="sorting" st-sort="tcTotal">TC Amount</th>
	       <th class="sorting" st-sort="bcTotal">BC Amount</th>
	       <th class="sorting" st-sort="createdName">Created By</th>
	       <th class="sorting" st-sort="createdDt">Created Dt</th>
	       <th class="sorting  width_10" st-sort="fileList">Attachments</th>
	       <th class="text-center">Action</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objPuInvHdrLstBean in displayedCollection">
	       <td class="">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" name="post[]">
	         <i></i>
	        </label>
	        <td class="sorting ">{{objPuInvHdrLstBean.purchaseDraftNo}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.puchaseInvoiceNo}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.voyageName}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.puchaseInvoiceDate}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.supplier}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.description}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.currency}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.tcTotal | number:3}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.bcTotal | number:3}}</td>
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
	          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objPuInvHdrLstBean.purchaseDraftNo,$index)"></i>
	         <span ng-if="objPuInvHdrLstBean.urIsDelete=='t' || objPuInvHdrLstBean.createdBy == objPuInvHdrLstBean.loginId">
	          <i class="fa fa-trash-o text-danger-dker text"
               data-ng-click="deleteRow(objPuInvHdrLstBean.purchaseDraftNo,$index)"></i>
	         </span>
	       </td>
	      </tr>
	     </tbody>
	    </table>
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