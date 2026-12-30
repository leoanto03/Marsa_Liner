<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayedBunkerConfirmCollection" st-safe-src="rowBunkerConfirmCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
    <div class="panel panel-default">
      <div class="panel-body float-left padding-0">  	
	   <div class="table-responsive ">
	    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class="width_1"></th>
	       <th class="sorting width_8 text_center" st-sort="bunkerConfirmNo">Reference ID</th>
	       <th class="sorting width_15" st-sort="quotationId">Quotation Id	</th>
	       <th class="sorting width_10" st-sort="bunkerRequestNo">Bunker Request No</th>
	       <th class="sorting width_10" st-sort="supplierName">Supplier Name</th>
	       <th class="sorting width_6" st-sort="qdate">Quotation Date</th>
	       <th class="sorting width_6" st-sort="fuelOil">Fuel oil</th>
	       <th class="sorting width_6" st-sort="gasOil">Gas Oil</th>
	       
	      </tr>
	     </thead>	     
	     <tbody>
	     <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" 
	     	ng-repeat="objItem in displayedBunkerConfirmCollection" class="bunker_type_cls">
	         <td class="width_1"></td>	        
		     <td class="sorting width_8">
	      		<a ng-click="view(objItem.bunkerConfirmRefNo)">
		     		<span tooltip="{{objItem.bunkerConfirmRefNo}}" class="tool-tip-span font-blue" ng-bind="objItem.bunkerConfirmRefNo"></span>
		     	</a>
		     </td>
		     <td class="width_15" ng-bind="objItem.quotationId"></td>
		     <td class="width_10" ng-bind="objItem.bunkerRequestNo"></td>     
		     <td class="width_10"  ng-bind="objItem.supplierName"></td>
		     <td class="text-right width_6"  ng-bind="objItem.qdate"></td>
		     
		     <td class="text-right width_6"  
		     ng-bind="objItem.bunkerRateList[0]"></td>
		     
		     <td class="text-right width_6" ng-bind="objItem.bunkerRateList[1]"></td>
	     </tr>
	      <tr x-ng-show="showEmptyLabel">
	       <td colspan="9">No Records Found</td>
	      </tr>
	      </tbody>
	      </table>
	   </div>
	   <div class="form-actions">
	     <div class="row">
	      <div class="col-md-12">
	          <button class="btn btn-danger" ng-click="cancelConfirm()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	      </div>
	     </div>
	    </div>
	   <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
	  </div> <!-- /panel-body -->
	</div> <!-- /panel, panel-default -->
 </div>
</div>
