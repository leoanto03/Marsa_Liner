<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	
	   <%@include file="/views/layout/panel-header.jsp"%>
	   
	  </div><!-- /panel-heading -->
	  <div class="panel panel-default">			
	  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
	   <div class="table-responsive">
	    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
	     <thead class="dataTables-Main-Head">
	      <tr role="row">
	       <th class="width_1"></th>
	       <th class="sorting width_10" st-sort="objAdminBudgetListItem.budgetNo">Budget No</th>
	       <th class="sorting width_10" st-sort="objAdminBudgetListItem.fromDate">From Dt</th>
	       <th class="sorting width_10" st-sort="objAdminBudgetListItem.toDate">To Dt</th>
	       <th class="sorting width_10 text-wrap" st-sort="objAdminBudgetListItem.accountHeadName">Account Name</th>
	       <th class="sorting width_10 text-wrap text-wrap-amtusd" st-sort="objAdminBudgetListItem.costCentre">Cost Centre</th>
	       <!-- <th class="width_5">Action</th> -->
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objAdminBudgetListItem in displayedCollection">
	       <td class="width_1" cs-select="objAdminBudgetListItem"></td>
	       <td class="width_10"><a ng-click="view(objAdminBudgetListItem.budgetNo)">
			             <span tooltip="{{objAdminBudgetListItem.budgetNo}}" class="tool-tip-span font-blue" ng-bind="objAdminBudgetListItem.budgetNo"></span>
			         </a>
	       </td>
	       <td class="width_10" ng-bind="objAdminBudgetListItem.fromDate"></td>
	       <td class="width_10" ng-bind="objAdminBudgetListItem.toDate"></td>
	       <td class="width_10">
	        <span tooltip="{{objAdminBudgetListItem.accountHeadName}}" class="tool-tip-span text-wrap" ng-bind="objAdminBudgetListItem.accountHeadName"></span>
	       </td>
	       <td class="width_10  text-right" ng-bind="objAdminBudgetListItem.costCentre"></td>	       
	      <!--  <td class="width_5 td-actions text-center">	       
	        <span>
	         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objAdminBudgetListItem.budgetNo)" tooltip="Edit"></i>
	        </span>
	        <span>
	         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objAdminBudgetListItem.budgetNo)" tooltip="Delete"></i>
	        </span>
	       </td> -->
	      </tr>
	     </tbody>
	    </table>
	   </div>
	   <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
	  </div>
	 </div>
	</div><!-- /panel-default -->
</div> <!-- /wrapper-md -->
