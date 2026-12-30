<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
  <input type="hidden" value="${form_code}" id="form_code_id" />
   <div class="table-responsive">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>       
       <th class="sorting width_15" st-sort="surveyorInvoiceNo">Survey Invoice No</th>
       <th class="sorting width_12" st-sort="bunkerConfNo">Bunker Conf No</th>       
       <th class="sorting width_10" st-sort="vesselName">Vessel</th>
       <th class="sorting width_12" st-sort="surveyorInvoiceDate">Surveyor Date</th>
       <th class="sorting width_13" st-sort="supplierName">Surveyor</th>
       <th class="sorting width_10" st-sort="partyInvoiceNo">Invoice No</th>
       <th class="sorting width_10" st-sort="partyInvoiceNo">Invoice Amt</th>
       <th class="sorting width_5" st-sort="status">Status</th>              
       <th class="text-center width_15">Action</th>
      </tr>
     </thead>
     <tbody>
     	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" class="bunker_type_cls">
	    	<td class="width_1" cs-select="objItem"></td>
	      	<td class="width_8">
				<span tooltip="{{objItem.surveyorInvoiceNo}}" class="tool-tip-span font-blue" ng-bind="objItem.surveyorInvoiceNo"></span>
			
		    </td>
		    
		    <td class="width_8" ng-bind="objItem.bunkerConfNo"></td>
		    <td class="width_10">
	       		<span tooltip="{{objItem.vesselName}}" class="tool-tip-span text-wrap" ng-bind="objItem.vesselName"></span>
	      	</td>
	      	<td class="width_10" ng-bind="objItem.surveyorInvoiceDate"></td>
	      	<td class="width_15" ng-bind="objItem.supplierName"></td>
	      	<td class="width_10" ng-bind="objItem.partyInvoiceNo"></td>
	        <td class="width_10">{{objItem.tcAmount}}</td>
	      	<td class="width_5" ng-bind="objItem.status"></td>
	      	<td class="td-actions text-center width_15">
		       	<span>
		        	<i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objItem)" tooltip="Edit"></i>
		       	</span>
		        <span class="edit-button  padding-right-5"  data-ng-if="objItem.status === 'Pending'" 
	         	data-ng-click="approve(objItem)" >
		         <i class="fa  fa-check-circle text-dark text"></i>
		        </span>
		      	<span>
		        	<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem)" tooltip="Delete"></i>
		       	</span>	         
	      	</td>
      	</tr>
      	<tr x-ng-show="showEmptyLabel">
       		<td colspan="9">No Records Found</td>
      	</tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>
 <script type="text/ng-template" id="srEntryDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeCBPDialog()">Cancel</button>
</div>
 </script>