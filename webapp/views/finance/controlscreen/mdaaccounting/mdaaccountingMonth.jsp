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
      
      <span class ="padding-left-10" ng-if="mdaAccounting.userAgent=='True' || mdaAccounting.userId=='M001' ||  mdaAccounting.userId=='E880'" >
     	<a class="btn btn-success btn-sm" data-ng-click="addNILMSA()">Submit NIL MSA</a>           
      </span>
     
     
     </div>
     
 </div>
 
						
						
						
						
   <div class="table-responsive ">
   
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="sorting width_10" st-sort="companyName">Company</th>
       <th class="sorting width_15" st-sort="year">Year</th>
              <th class="sorting width_15" st-sort="month">Month</th>
       
      
       <th class="sorting width_30" st-sort="supplierName">Agent Name</th>
       <th class="sorting width_15" st-sort="msaClosingBalanceBcAmount">Closing Balance (USD)</th>
        <th class="sorting width_10" st-sort="status">Approve Status</th>
                <th class="sorting width_10" st-sort="status">Submit Status</th>
        
       <th class="text-center width_18">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objMdaBean in displayedCollection">
      <td class="sorting width_10">{{objMdaBean.companyName}}</td>
       <td class="sorting width_15">{{objMdaBean.year}}</td>
             <td class="sorting width_15">{{objMdaBean.monthName}}</td>
      
       <td class="sorting width_30">{{objMdaBean.supplierName}}</td>
       <td class="width_15">{{objMdaBean.msaClosingBalanceBcAmount | number:2}}</td>
       <td class="width_10">{{objMdaBean.status1}}</td>
              <td class="width_10">{{objMdaBean.submitstatus}}</td>
       
       <td class=" td-actions text-center width_18" ng-if="mdaAccounting.userId=='M001'">
       
	        <span ng-if="objMdaBean.isAdd=='Y'">
              <i class="fa fa-plus  text" data-ng-click="addMonthlyDisbursement(objMdaBean)"></i>
             </span> 
             
              <span ng-if="objMdaBean.isAdd=='N'">
              <i class="fa fa-eye  text" data-ng-click="viewMonthlyDisbursement(objMdaBean)"></i>
             </span> 
	         
	         <span ng-if="objMdaBean.status=='P'" >
	          <t></t><i class="fa fa-pencil text-success padding-both-side-5  text" data-ng-click="editMonthlyDisbursement(objMdaBean)"></i>
	         </span>
        	
	    </td>
	    
       
       <td class=" td-actions text-center width_18" ng-if="mdaAccounting.userId!='M001'">
       
   		    <span ng-if="objMdaBean.isAdd=='Y' && mdaAccounting.userId=='E880' && (objMdaBean.supplierName == 'MARSALINER SHIPPING PTE LTD' || objMdaBean.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' 
   		    || objMdaBean.supplierName == 'TRANSWORLD GLS (S) PTE LTD')">
              <i class="fa fa-plus  text" data-ng-click="addMonthlyDisbursement(objMdaBean)"></i>
             </span> 
             
             <span ng-if="objMdaBean.submitstatus=='Pending' && mdaAccounting.userId=='E880' && (objMdaBean.supplierName == 'MARSALINER SHIPPING PTE LTD' || objMdaBean.supplierName == 'QINGDAO BURNASIA INTERNATIONAL LOGISTICS CO LTD' 
   		    || objMdaBean.supplierName == 'TRANSWORLD GLS (S) PTE LTD')" >
	          <t></t><i class="fa fa-pencil text-success padding-both-side-5  text" data-ng-click="editMonthlyDisbursement(objMdaBean)"></i>
	         </span>
	         
	        <span ng-if="objMdaBean.isAdd=='Y' && mdaAccounting.userAgent=='True'">
              <i class="fa fa-plus  text" data-ng-click="addMonthlyDisbursement(objMdaBean)"></i>
             </span> 
             
              <span ng-if="objMdaBean.isAdd=='N'">
              <i class="fa fa-eye  text" data-ng-click="viewMonthlyDisbursement(objMdaBean)"></i>
             </span> 
             
            <security:authorize access="hasRole('F0413_${approve}')">
	        <span ng-if="(objMdaBean.submitstatus=='Submitted' || objMdaBean.status=='PA') && mdaAccounting.userId=='E108'">
	          <t></t><i class="fa fa-check padding-both-side-5  text" data-ng-click="approve(objMdaBean)"></i>
	         </span>
	         </security:authorize> 
	         
	         <span ng-if="objMdaBean.submitstatus=='Pending' && mdaAccounting.userAgent=='True'" >
	          <t></t><i class="fa fa-pencil text-success padding-both-side-5  text" data-ng-click="editMonthlyDisbursement(objMdaBean)"></i>
	         </span>
	         
	         <span ng-if="objMdaBean.submitstatus=='' && mdaAccounting.userId!='M001' && mdaAccounting.userAgent=='False'" >
	          <i class="fa fa-eye  text" data-ng-click="addMonthlyDisbursementNonAgent(objMdaBean)"></i>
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
