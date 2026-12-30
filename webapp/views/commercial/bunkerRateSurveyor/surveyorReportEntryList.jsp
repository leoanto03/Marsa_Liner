<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th rowspan="2" valign="middle" class="width_1"></th>       
      <th rowspan="2" valign="middle" class="width_8" st-sort="surveyorEntryNo">Survey Entry No</th> 
       <th rowspan="2" valign="middle" class="width_8" st-sort="surveyorEntryNo">Bunker Conf No</th>       
       <th rowspan="2" valign="middle" class="width_10" st-sort="vesselName">Vessel</th>
       <th rowspan="2" valign="middle" class="sorting width_8" st-sort="voyage">Voyage</th>
        <th rowspan="2"  valign="middle" class="sorting width_10" st-sort="surveyorDate"> Date of Surveyor</th>
        <th rowspan="2"  valign="middle" class="sorting width_10" st-sort="supplierName">Bunker Supplier</th> 
          <th colspan="2" valign="middle"  class="subTable-brs text-center" >Received Qty</th> 
       <th rowspan="2" valign="middle" class="sorting width_10" st-sort="surveyorName">Surveyor</th>   
       <th rowspan="2" valign="middle" class="text-center width_5">Action</th>
      </tr>
        <tr>
    
          <th class="subTable-brs text-center" >as per BDN</th> 
         <th class="subTable-brs text-center" >as per Surveyor</th>   
       
      </tr>
     </thead>
     <tbody>
     	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" class="bunker_type_cls">
	    	<td class="width_1" cs-select="objItem"></td>
	      	<td class="width_8"><a ng-click="view(objItem.surveyorEntryNo)">
				<span tooltip="{{objItem.surveyorEntryNo}}" class="tool-tip-span font-blue" ng-bind="objItem.surveyorEntryNo"></span>
				</a>
		    </td>
		    
		    <td class="width_8" ng-bind="objItem.bunkerConfNo"></td>
	      	<td class="width_10">
	       		<span tooltip="{{objItem.vesselName}}" class="tool-tip-span text-wrap" ng-bind="objItem.vesselName"></span>
	      	</td>
	      	<td class="width_8" ng-bind="objItem.voyage"></td>
           <td class="width_10" ng-bind="objItem.surveyorDate"></td>
	       <td class="width_30 text-ellipsis overflow-visible" ng-bind="objItem.supplierName"></td> 
	      	<td class="width_10" ng-bind="objItem.asPerBDN"></td>
           <td class="width_10" ng-bind="objItem.asPerSurveyor"></td>
              <td class="width_10" ng-bind="objItem.surveyorName"></td>
	    
	      	<td class="td-actions text-center width_5">
		       	<span>
		        	<i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objItem.surveyorEntryNo)" tooltip="Edit"></i>
		       	</span>
		      	<span>
		        	<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.surveyorEntryNo)" tooltip="Delete"></i>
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