<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_20" st-sort="conId">Country Code</th>
       <th class="sorting width_30" st-sort="conName">Country Name</th>
       <th class="sorting width_30" st-sort="conAbb">Country Abbrevation</th>
       <th class="sorting width_30" st-sort="portAbb">Port Abbrevation</th>
       <th class="sorting width_30" st-sort="portAbb">Region</th>
       <th class="sorting width_30" st-sort="clientType">Client Type</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCountryItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objCountryItem.conId}}</td>
       <td>{{objCountryItem.conName}}</td>
       <td>{{objCountryItem.conAbb}}</td>
       <td>{{objCountryItem.portAbb}}</td>
       <td>{{objCountryItem.region}}</td>
       <td>{{objCountryItem.clientType}}</td>
		<td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objCountryItem.conId,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objCountryItem.conId,$index)"></i>
         </span>
        </security:authorize> 
        <security:authorize
									access="hasRole('${form_code}_${loc_flag}')">
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="CountrySync" aria-hidden="true"
										data-ng-click="syncCountry(objCountryItem.conId,$index)"></i>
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