<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="wrapper-md">
   <div class="panel panel-default">
    <div class="panel-body">
     <form class="form-horizontal" name="RecentlyChangedForm" role="form" novalidate method="post">
	   	<div class="row book-widget-row">
	   		<div class="col-sm-12 col-md-12 col-lg-12">	
			   <div class="form-group">
								<label class="col-md-2 control-label">Form Name <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-4">
									<selectivity list="formNameList"
										property="RecentlyChangedData.formName"
										ng-model="RecentlyChangedData.formName" id="formName"
										name="formName" 
										validation="required" friendly-name="formName"
										form-name="RecentlyChangedForm"></selectivity>
								</div>
							
        						<label class="col-md-2 control-label">Changes <span 
        						style="color: red;">*</span>
      						  </label>
      						  <div class="col-md-4">
        					
        							 <textarea ng-model="RecentlyChangedData.changes" name="changes" friendly-name="changes" 
        							 id="changes" class="custom-scroll width_100"  rows="2" maxlength="150"
        							 style="resize: none" form-name="RecentlyChangedForm" >
         							</textarea>
     					
       							 </div>
    						   </div>	 
    						   <div class="form-group"> 
    						   <label class="col-md-2 control-label">Implemented Date <span
									style="color: red;">*</span>
								</label>
								
								 <div class="col-md-4">
							       	<ng-bs3-datepicker data-ng-model="RecentlyChangedData.implDate" name="implDate" 
							       	id="implDate" form-name="RecentlyChangedForm" friendly-name="date"  />
							        </div>
						     									
								<!-- <div class="col-md-5">
         			<div class='input-group date datetimepick'>
         			 <input type="text" class="form-control" ng-model="RecentlyChangedData.implDate" placeholder="dd/mm/yyyy" id="implDate"  friendly-name="date"
         			  value="{{RecentlyChangedData.implDate}}" validation="required" name="date" /> <span class="input-group-addon"> 
         			  <span class="glyphicon glyphicon-calendar"> </span>
     						     </span>
     					    </div>
        					</div> -->
        					
        					<label class="col-md-2 control-label">User Name <span 
        						style="color: red;">*</span>
      						  </label>
      	
      						 <div class="col-md-4">
        						 <selectivity list="userList"  property="RecentlyChangedData.userName"
        						 ng-model="RecentlyChangedData.userName" id="userName"
								 name="userName" 
								 validation="required" friendly-name="userName"
								 form-name="RecentlyChangedForm"></selectivity>
       							 <!-- <select ng-model="user" class="form-control input-sm" ng-change="getUserPermissions()" ng-options="objUser as objUser.userName for objUser in userList"></select> -->
       						</div>        					
    						   </div>   						
	     				</div> 
	    			  </div> 
	    
	     	<div class="form-actions">
		       <div class="row">
		        <div class="col-md-12">
		       		        <button class="btn btn-success" ng-if="!isEdit"  type="submit"
					         ng-click="save(RecentlyChangedForm, RecentlyChangedData)" >
					          <i class="fa fa-save"></i> Save
					         </button>
					         
					         <button class="btn btn-success" ng-if="isEdit" 
					           type="submit" ng-click="save(RecentlyChangedForm, RecentlyChangedData)" >
					            <i class="fa fa-save"></i> Update
					         </button>
					        	         
		        				<button class="btn btn-info" tooltip="Reset" ng-if="!isEdit"
								type="button" ng-click="resetValue()">
									<i class="fa fa-undo"></i> Reset
								</button>
								
								<button class="btn btn-info" tooltip="Reset" ng-if="isEdit"
								type="button" ng-click="resetValue()">
									<i class="fa fa-undo"></i> Reset
								</button>
							
							<button class="btn btn-danger" ng-click="cancel()" type="button">
		               			  <i class="fa fa-close"></i> Cancel
		         			</button>
		        </div>
		       </div>
	      	</div>
		</form>
    </div>
   </div>
  </div>
 </div>
</div>