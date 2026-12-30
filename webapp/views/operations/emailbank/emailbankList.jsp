<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
  
   <div class="table-responsive ">
    <form class="form-horizontal" novalidate>
   	<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>							
							<!-- <div class="pull-right"> -->
							<div class="row text-center">
							<div class="col-sm-12 col-md-12 col-lg-12">
								
								<button id="exportXl" class="btn btn-primary" data-ng-click="excel()" type="button"  style="float: right; margin-right: 10px; margin-top: 10px; margin-bottom: 10px;">												<i class="fa fa-print"></i> Export
											</button>
							</div>
							</div>
							</fieldset>
						</div>
					</div>
					</form>
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting" st-sort="emailBankID">Email Bank Code</th>
       <th class="sorting" st-sort="customercode">Customer Code</th>
       <th class="sorting" st-sort="customerShortName">Customer Short Name</th>
       <th class="sorting" st-sort="customer">Customer Name</th>
       <th class="sorting" st-sort="customerCategory">Customer Category</th>
       <th class="width_5">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objServiceMasterItem in displayedCollection">
        <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       
       <td>
       	   <a ng-click="viewRow(objServiceMasterItem.emailBankID,$index)">
		             <span tooltip="{{objServiceMasterItem.emailBankID}}" class="tool-tip-span font-blue">{{objServiceMasterItem.emailBankID}}</span>
		         </a>
	</td>
       
       <td>{{objServiceMasterItem.customercode}}</td>
      
       <td>{{objServiceMasterItem.customer}}</td>
       <td>{{objServiceMasterItem.customerShortName}}</td>
          <td>{{objServiceMasterItem.customerCategory}}</td>
       
        <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objServiceMasterItem.emailBankID,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objServiceMasterItem.emailBankID,$index)"></i>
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
 </div>
</div>
