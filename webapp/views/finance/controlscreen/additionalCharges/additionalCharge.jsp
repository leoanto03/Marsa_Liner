<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <%-- <security:authorize access="hasRole('${form_code}_${add}')">
    <button class="btn btn-sm btn-success" ng-click="addExpenseType()" >
      <span class="fa fa-plus">Add Expense Type</span>      
     </button>
     </security:authorize> --%>
  <div class="panel-body float-left padding-0">
  <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <span class="padding-left-10"> <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Disbursement_Accounting_GFS','Disbursement Accounting Help')"> Help
        video </a>
      </span>
     </div>
    </div>
   <div class="table-responsive ">
    
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       
       <th class="sorting width_6" st-sort="disbursemnetCode" >Additional Charge Code</th>
       <th class="sorting width_5" st-sort="supplierName" >Vessel</th>
       <th class="sorting width_5" st-sort="monthOfYear" >Voyage</th>
       <th class="sorting width_5" st-sort="disdisbursemnetDate1">Port</th>
       <th class="sorting width_5" st-sort="voyageNo" >Cost Type</th>
       <th class="width_05">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="CompanyDetailsCollections in displayedCollection" data-ng-click="CheckboxSelect({{$index}})">
       
       <td ng-show="true"> <span
         tooltip="{{CompanyDetailsCollections.acId}}" class="tool-tip-span font-blue" data-ng-click="view(CompanyDetailsCollections)">{{CompanyDetailsCollections.acId}}</span>
       </a></td>
<!--        <td ng-show="true"><a href="#/transaction/accountpayables/disbursementaccountingt/view/{{CompanyDetailsCollections.disbursemnetCode}}/true/view"> <span -->
<!--          tooltip="{{CompanyDetailsCollections.supplierName}}" class="tool-tip-span font-blue">{{CompanyDetailsCollections.supplierName}}</span></a></td> -->
         
         
     <td ng-show="true">{{CompanyDetailsCollections.vesselCode}}</td>    
       <td ng-show="true">{{CompanyDetailsCollections.voyageNo}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.portCode}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.costType}}</td>
       <td class=" td-actions text-left"><security:authorize access="hasRole('${form_code}_${modify}')">
         <span > <i class="fa  fa-pencil text-success text"
          data-ng-click="edit(CompanyDetailsCollections)"></i>
         </span>
        </security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
         <span > <i class="fa fa-trash-o text-danger-dker text"
          data-ng-click="deleteRow(CompanyDetailsCollections)"></i>
         </span>
        </security:authorize> <%--  <security:authorize access="hasRole('${form_code}_${approve}')">
                                  <span ng-if="CompanyDetailsCollections.status=='PENDING'">
                                    <i class="fa fa-check  text" data-ng-click="approve(CompanyDetailsCollections.disbursemnetCode)"></i>
                                   </span>
                                  </security:authorize>
                                  
                                  
                                  <span ng-if="CompanyDetailsCollections.status=='APPROVED'">
                                    <i class="fa fa-plus  text" data-ng-click="viewAllocation(CompanyDetailsCollections)"></i>
                                   </span> --%></td>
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