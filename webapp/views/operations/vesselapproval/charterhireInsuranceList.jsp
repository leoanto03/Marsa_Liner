<style>


.brk{
width:120px;
     display:block;
    word-break:break-all;
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
    <div class="panel-body padding-0">
   <div class="table-responsive ">
   <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <!-- <th class="sorting width_10" st-sort="vesselCode">Vessel Code</th> -->
       <th class="sorting width_15" st-sort="vesselName">Vessel Name</th>
       <th class="sorting width_10" st-sort="insuranceType">Insurance Type</th>
       <th class="sorting width_10" st-sort="periodFrom">From Date</th>
       <th class="sorting width_10" st-sort="periodTo">To Date</th>
       <th class="sorting width_10" st-sort="amount">Amount</th>
       <!-- <th class="sorting width_10" st-sort="invoiceNo">Invoice Number</th> -->
       <th class="sorting width_10 " st-sort="remarks">Remarks</th> 
      </tr>
      <tr>
      <th>
      </th>
      <!-- <th>
         <input st-search="vesselCode" placeholder="Code" class="input-sm form-control" type="search" />
        </th> -->
         <th>
         <input st-search="vesselName" placeholder="Name" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="insuranceType" placeholder="Type" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="periodFrom" placeholder="From Date" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="periodTo" placeholder="To Date" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="amount" placeholder="Amount" class="input-sm form-control" type="search" />
        </th>
        <!-- <th>
         <input st-search="invoiceNo" placeholder="Number" class="input-sm form-control" type="search" />
        </th> -->
        <th>
         <input st-search="remarks" placeholder="Remarks" class="input-sm form-control" type="search" />
        </th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objempmasterItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <!-- <td>{{objempmasterItem.vesselCode}}</td> -->
       <td>{{objempmasterItem.vesselName}}</td>
       <td>{{objempmasterItem.insuranceType}}</td>
       <td>{{objempmasterItem.periodFrom}}</td>
       <td>{{objempmasterItem.periodTo}}</td>
       <td align ="right">{{objempmasterItem.amount}}</td>
       <!-- <td>{{objempmasterItem.invoiceNo}}</td> -->
       <td>{{objempmasterItem.remarks}}</td>       
      </tr>
     </tbody>
    </table>
   </div>
     <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
	  <div class="form-actions">
	   <div class="row">
	    <div class="col-md-12" id="draft">
	     <button class="btn btn-danger" ng-click="goBack()" type="button">
	      <i class="fa fa-arrow-left"></i>
	      Back
	     </button>
	    </div>
	   </div>
	  </div>
  <!-- end widget content -->
 </div>
</div>