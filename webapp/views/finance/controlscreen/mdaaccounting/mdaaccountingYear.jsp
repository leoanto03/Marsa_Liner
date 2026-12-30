<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="F0413" id="form_code_id" />
  <div class="panel-body">
  
  <div class="row">
  <div class="col-sm-12 col-md-12 col-lg-12">
   <span class ="padding-left-10">
     <a class="btn btn-success btn-sm" data-ng-click="helpVideo('MDA','MDA Help')">Help video </a>           
      </span>
     
     </div>
 </div>
 
						
						
						
						
   <div class="table-responsive ">
   
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="sorting width_15" st-sort="companyName">Company</th>
       <th class="sorting width_20" st-sort="monthOfYear">Year</th>
      
       <th class="sorting width_30" st-sort="supplierName">Agent Name</th>
        <th class="sorting width_10" st-sort="status">Status</th>
       <th class="text-center width_18">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objMdaBean in displayedCollection">
      <td class="sorting width_20">{{objMdaBean.companyName}}</td>
       <td class="sorting width_20">{{objMdaBean.year}}</td>
      
       <td class="sorting width_30">{{objMdaBean.supplierName}}</td>
       <td class="width_10">{{objMdaBean.status1}}</td>
       
       <td class=" td-actions text-center width_18" >
       
	        <span>
              <i class="fa fa-plus  text" data-ng-click="addMonthDisbursement(objMdaBean)"></i>
             </span> 
	    </td>
	    
       
       <td class=" td-actions text-center width_18" ng-if="mdaAccounting.userId!='M001'">
       
	        <span ng-if="mdaAccounting.userAgent=='True'">
              <i class="fa fa-plus  text" data-ng-click="addMonthDisbursement(objMdaBean)"></i>
             </span> 
        	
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
