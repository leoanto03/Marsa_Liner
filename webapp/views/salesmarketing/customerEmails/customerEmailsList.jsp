
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="customerList">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_1">
             <!-- <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label> -->
            </th>
            <th class="sorting width_5" st-sort="customerCode">Customer Code</th>
            <th class="sorting width_15" st-sort="customerName">Customer Name</th>
            <th class="sorting width_5" st-sort="customerShortName">Customer Short Name</th>
            <th class="sorting width_5" st-sort="countryName">Country Name</th>
            <th class="sorting width_5" st-sort="financeAttn">Schedule Email ID</th>
            <th class="sorting width_5" st-sort="financeAttn">Arrival Notice Contact Person Email</th>
             <th class="sorting width_5" st-sort="invoiceEmailId">TDR Contact Email</th>
            <th class="text-center  width_5" >Action</th>
           </tr>
     <!--       <tr>
           <th></th>
           <th>
            <input st-search="customerCode" placeholder="Customer Code" class="input-sm form-control" type="search" />
           </th>
           <th>
            <input st-search="customerName" placeholder="Customer Name" class="input-sm form-control" type="search" />
           </th>
           <th>
            <input st-search="customerShortName" placeholder="Customer Short Name" class="input-sm form-control" type="search" />
           </th>
            <th>
            <input st-search="countryName" placeholder="Country Name" class="input-sm form-control" type="search" />
           </th>

           <th></th>
          </tr> -->
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCustomerItem in displayedCollection" >
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label>
            </td>
            <td class="sorting width_5">{{objCustomerItem.customerCode}}</td>
            <td class="sorting width_15">{{objCustomerItem.customerName}}</td>
            <td class="sorting width_5">{{objCustomerItem.customerShortName}}</td>
            <td class="sorting width_5">{{objCustomerItem.countryName}}</td>
            <td class="sorting width_5">{{objCustomerItem.mloemail}}</td>
            <td class="sorting width_5">{{objCustomerItem.arrivalnoticeemail}}</td>
            <td class="sorting width_5">{{objCustomerItem.mlobookingemail}}</td>
            <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objCustomerItem,$index)"></i>
         </span>
        </security:authorize>
       </td>
           </tr>
          </tbody>
         </table>
        </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>