<style>

.approverMail .dropdown-menu{
    height: 300px;
    overflow: hidden;
    overflow-y: scroll;
}    

</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  	<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel panel-default">
   <div class="panel-body">
    <div>     <!-- class="table-responsive" -->
    
    
    
    
    <form class="form-horizontal" name="claimApproverMappingForm" novalidate method="POST">
	    <div class=""><!-- form-actions -->
	     	<div class="row">
	      		<div class="col-md-12">
				    <div class="row book-widget-row" ng-hide="showCopyWizard">
						     <div class="col-md-1">
						     </div>
						     <div class="col-md-5">
						      <div class="form-group">
						       <label class="col-md-4 control-label">Department<span
								style="color: red;">*</span></label>
						       <div class="col-md-8">
						         <!-- <selectivity list="userList"  property="user.userId"></selectivity> -->
						         <selectivity list="departmentList"	property="claimApproverMapping.department" id="department" validation="required" friendly-name="Department"
																form-name="claimApproverMappingForm" name="department" ng-model="claimApproverMapping.department"></selectivity>
						       </div>
						      </div>
						     
						      <div class="form-group">
						       <label class="col-md-4 control-label">Employee Name<span
								style="color: red;">*</span></label>
						       <div class="col-md-8">
						         <!-- <selectivity list="userList"  property="user.userId"></selectivity> -->
						         <selectivity list="employeeList"	property="claimApproverMapping.employee" id="employee" validation="required" friendly-name="Employee"
																form-name="claimApproverMappingForm" name="employee" ng-model="claimApproverMapping.employee"></selectivity>
						       </div>
						      </div>
						     </div>

						     <div class="col-md-5">
						      <div class="form-group">
						       <label class="col-md-4 control-label">Approver Level<span
								style="color: red;">*</span></label>
						       <div class="col-md-8 approverMail">        
						       					<selectivity list="approverLevelList"	property="claimApproverMapping.approverLevel" id="approverLevel" validation="required" 
						       					friendly-name="approverLevel" form-name="claimApproverMappingForm" name="approverLevel" ng-model="claimApproverMapping.approverLevel"></selectivity>
						       		 
						           <!-- <selectivity list="companyList"  property="company.companyCode"></selectivity> -->   
						           <!-- <input type="text" class="form-control input-sm" ng-disabled="isAdd" id="txtPhysicalSupplier" name="Physical Supplier"  
											ng-model="purchaseOrderNewObj.physicalSupplier"  	ng-if="!accountHeadData.edit"												
												typeahead="ac.id as ac.text for ac in physicalSupplierList| filter:$viewValue |limitTo:10"  
												typeahead-min-length='1' typeahead-input-formatter="fetchSelectedPhysicalSupplier($model,purchaseOrderNewObj)" /> -->
												
									<!-- <input type="text" class="form-control input-sm" id="txtLevelOneApprover" name="LevelOneApprover"  
											ng-model="claimApproverMapping.levelOneApprover" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMapping)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingForm"/> -->
												<!-- ng-if="!accountHeadData.edit"    ng-disabled="isAdd"--><!-- ac.id as -->
												<!-- <br>
						           <selectivity list="level1ApproverList"	property="claimApproverMapping.levelOneApprover" id="levelOneApprover" validation="required" friendly-name="levelOneApprover"
																form-name="claimApproverMappingForm" name="levelOneApprover" ng-model="claimApproverMapping.levelOneApprover"></selectivity>      -->  
						       </div>
						      </div>
						     
						      <div class="form-group">
						       <label class="col-md-4 control-label"><!-- Level 2 Approver -->Email-Id<span
								style="color: red;">*</span></label>
						       <div class="col-md-8 approverMail">         
						       <input type="text" class="form-control input-sm" id="txtLevelOneApprover" name="LevelOneApprover"  
											ng-model="claimApproverMapping.approverEmailId" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMapping)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingForm"/>
						       	<!-- <input type="text" class="form-control input-sm" id="txtLevelTwoApprover" name="LevelTwoApprover"  
											ng-model="claimApproverMapping.levelTwoApprover" typeahead=" ac.text for ac in level2ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel2Approver($model,claimApproverMapping)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingForm"/> -->
												
												
						       	<!-- <selectivity list="level2ApproverList"	property="claimApproverMapping.levelTwoApprover" id="levelTwoApprover" validation="required" friendly-name="levelTwoApprover"
																form-name="claimApproverMappingForm" name="levelTwoApprover" ng-model="claimApproverMapping.levelTwoApprover"></selectivity> -->
						       </div>
						      </div>
						     </div>
						     
						     <div class="col-md-1">
						     </div>

				    </div>
	    		</div>
	     	</div>
	    </div>
    
	    <div class="form-actions">
	     <div class="row">
	      <div class="col-md-12">
	       <button class="btn btn-success" type="submit" ng-click="save(claimApproverMapping)" ng-hide="">
	        <i class="fa fa-save"></i>
	        Save
	       </button>
	       <!-- <button class="btn btn-success" type="submit" ng-click="update()" ng-hide="">
	        <i class="fa fa-save"></i>
	        Update
	       </button> -->
	       <button class="btn btn-info" type="submit" ng-click="reset()" ng-hide="">
	        <i class="fa fa-refresh"></i>
	        Reset
	       </button>
	 		
	      </div>
	     </div>
	    </div>
    </form>
    
    
     
    
    </div> 
    
    	<!-- /table-responsive -->
     	<%-- <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer> --%>

	   
	<br><br>
	<!-- <div class="panel panel-default panel-default-list" st-table="displayCollection" st-safe-src="rowCollection"> -->
		<div class="table-responsive ">
		    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
		     	<thead class="dataTables-Main-Head">
				      <tr>
				     	<!--   <th class="width_1"></th> -->
				       	<th class="sorting width_5 text-left" st-sort="department">Department</th>
				       	<th class="sorting width_5 text-left" st-sort="employee">Employee</th>
				       	<th class="sorting width_5 text-left" st-sort="approverEmailId">Approver Email-Id</th>
				       	<th class="sorting width_5 text-left" st-sort="approverLevel">Approver Level</th>				       	
				       	<th class="sorting width_1 text-left" st-sort="isActive">Status</th>       
				       	<th class="width_1 text-center">Action</th>
				      </tr>
		     	</thead>
		     	<tbody>
			      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex,objItem) in displayedCollection" class="claimApproverMapping">
			       <!-- <td class="width_5 text-center"><a ng-click="viewPurchase(objItem.purchaseOrderNo)">
					             <span tooltip="{{objItem.bunkerConf}}" class="tool-tip-span font-blue">{{objItem.bunkerConf}}</span>
					         </a>
			       </td> -->
			        <td class="width_4 text-left" ng-bind="objItem.department"></td>
			        <td class="width_4 text-left" ng-bind="objItem.employee"></td>
			        <td class="width_4 text-left" ng-bind="objItem.approverEmailId"></td>
			        <td class="width_4 text-left"><!-- ng-bind="objItem.approverLevel" -->
			        		<div data-ng-if="objItem.approverLevel === 'L1'">Level 1</div>
							<div data-ng-if="objItem.approverLevel === 'L2'">Level 2</div>
			        </td>
			        
			        <td class="width_1 text-left" ><!-- ng-bind="objItem.isActive" -->
			        		<div data-ng-if="objItem.isActive === 'Y'"><span
								style="color: Green;">Active</span></div>
							<div data-ng-if="objItem.isActive === 'N'"><span
								style="color: Red;">Inactive</span></div>
			        </td>  		
					
			       	<td class="td-actions text-center width_1">
					   <%-- <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
					        <span class="edit-button padding-right-5" data-ng-click="edit(objItem)" tooltip="Edit Row">
					         <i class="fa  fa-pencil text-success text"></i>
					        </span>
					   <%-- </security:authorize>
				       <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
				       
				       
				        <span class="delete-button" ng-if="objItem.isApproved=='N'" data-ng-click="delete(objItem)" title="Cancel PO">
				         <i class="fa fa-close text-danger-dker text"></i>
				        </span>
				        
				        
				        <!-- <span class="delete-button" ng-if="objItem.verifyRemarks!='BUNKER CANCELLED' && objItem.verifyFlag=='Y'" data-ng-click="cancelPO(objItem.purchaseOrderNo,$index,objItem.eStatus)" title="Cancel PO">
				         <i class="fa fa-close text-danger-dker text"></i>
				        </span> -->
				       <%-- </security:authorize> --%>
			       </td>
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
   
   
   <!-- </div> -->
   
   
   </div> <!-- /panel-body -->
   
   
   
  </div> <!-- /panel-default -->
 </div>
</div>



















        <%-- <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" role="grid" aria-describedby="dt_basic_info">
         <thead class="dataTables-Main-Head">
          <tr>
          <th class="sorting width_10" data-st-sort="companyName">Loan Code </th>  
           <th class="sorting width_10" data-st-sort="companyName">Company </th>        
           <th class="sorting width_10" data-st-sort="loanRefNo">Loan Ref No</th>
            <th class="sorting width_10" data-st-sort="loanAmount">Loan Amount</th>
           <th class="sorting width_10" data-st-sort="startDate">Start Date </th>               
           <th class="width_10 text-center table-heading" data-st-sort="endDate">End Date</th>
            <th class="sorting width_5">
           Action</th>   
           
          </tr>
         </thead>
         <tbody class="dataTables-Main-Body">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="loan in displayedCollection">
          <td>{{loan.loanCode}}</td>
           <td>{{loan.companyName}}</td>
           <td>{{loan.loanRefNo}}</td>      
           <td style="text-align: right;">{{loan.loanAmount1}}</td>
           <td>{{loan.startDate}}</td>
           <td>{{loan.endDate}}</td>      
           
            <td class=" td-actions text-center">
            <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(loan.loanCode)"></i>
        </span>
        </security:authorize>
		<security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(loan)"></i>
        </span>
        </security:authorize>
       </td>
          </tr>
         </tbody>
        </table>
     --%>
     
     
     
     
     
     
     
     
     
     
     
     
     
             <!-- <td class="width_4 text-left" ng-bind="objItem.remarks"></td>  -->       
        <!-- <td class="width_4 text-left">
        	<span ng-if="objItem.verifyRemarks!=null" ng-bind="objItem.verifyRemarks"></span>
        	<input type="text" class="form-control input-sm" ng-if="objItem.verifyRemarks==null" id="remarks{{trIndex}}" />
        </td>        
        <td class="width_4 text-center">
			<button class="btn btn-success" ng-if="objItem.verifyRemarks==null" ng-click="verify(objItem,trIndex)">Verify</button>
			<i class="glyphicon glyphicon-remove-sign text-danger-dker text" ng-if="objItem.verifyRemarks=='BUNKER CANCELLED'"></i>
			<i class="glyphicon glyphicon-ok-sign text-success text" ng-if="objItem.verifyRemarks!='BUNKER CANCELLED'&& objItem.verifyFlag=='Y'"></i>
		</td> -->
