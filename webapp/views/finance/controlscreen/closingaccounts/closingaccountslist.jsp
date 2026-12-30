<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
  <input type="hidden" value="${form_code}" id="form_code_id">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>

   <div class="panel panel-default panel-default-form ">
  <div class="panel-body float-left padding-0">
 
	
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="sorting width_10" st-sort="closing_acc_code">Closing Acct Code</th>
       <th class="sorting width_10" st-sort="fromDate">From Date</th>
       <th class="sorting width_10" st-sort="toDate">To Date</th>
        <!-- <th class="sorting width_10" st-sort="group_head_name">Group Head Name</th> -->
       <th class="sorting width_10" st-sort="toDate">Company</th>
       <th class="sorting width_10" st-sort="closedBy">Closed By</th> 
       <th class="sorting width_10" st-sort="journalno">JV Number</th>     
        <th class="sorting width_10" st-sort="status">Status</th>
         <!-- <th class="text-center">Action</th> -->
      </tr>
     </thead>
     
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" >
       <td class="sorting width_20"  ng-bind="objItem.closing_acc_code"></td>
       <td class="sorting width_20"  ng-bind="objItem.fromDate"></td>
       <td class="sorting width_20"  ng-bind="objItem.toDate"></td>
       <!--  <td class="sorting width_20"  ng-bind="objItem.group_head_name"></td> -->
       <td class="sorting width_20"  ng-bind="objItem.companyName"></td>
       <td class="sorting width_20"  ng-bind="objItem.closedBy"></td>
       <!-- <td class="sorting width_20"  ng-bind="objItem.journalno"></td> -->
       <td><a href="#/transaction/journalvoucher/view/{{objItem.journalno}}" target="_blank"> 
       		<span tooltip="{{objItem.journalno}}" class="tool-tip-span font-blue ng-scope ng-binding"><b>{{objItem.journalno}}</b></span>
       		</a>
       	</td>
         <td class="sorting width_15"  ><b>Closed</b></td>  
       <!--  <td>
               <button class="btn btn-success" type="button" ng-click="edit(objItem)" >
           <i class="fa fa-save"></i>
           Open
          </button>
          </td> -->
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
</div>