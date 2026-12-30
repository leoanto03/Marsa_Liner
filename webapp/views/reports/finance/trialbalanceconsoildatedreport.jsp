<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  					<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
    			<div class="row">
    			
    			<div class="col-sm-10 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
									<%-- <input type="hidden" id="companyCode" value="${user.companyCode}"> --%>
										<label class="col-md-5 control-label"> Application
											<span style="color: red;">*</span>
										</label>
											<div class="col-md-7">
											
											 <select id="txtApplication" multiple="multiple" name="multiselect[]" ng-model="applicationCodes"
											 ng-options="option.id as option.text for option in applicationList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in applicationList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
					     	
					     	
					     	<div class="col-sm-9 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
									<input type="hidden" id="companyCode" value="${user.companyCode}">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
											<div class="col-md-7">
											
											 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
					     	
					
					     	<div class="col-sm-8 col-md-2 col-lg-2">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="trialbalancecons.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							<div class="col-sm-7 col-md-2 col-lg-2">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="trialbalancecons.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div>
						
						
						
						
						
						
						
						
						 
						
						
														 
 								
						
					
				</div>
						
						<!-- Form Action -->
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						          		 
           							
           							 <security:authorize access="hasRole('${form_code}_${export}')">
           							<button class="btn btn-primary" ng-click="trialReportExcel()">
           							<!-- <a id="auditReport" stype="display:none" href="filePath/TrialBalanceConsoildatedReport.xlsx" 
           							download="TrialBalanceConsoildatedReport.xlsx"></a> -->
            								<i class="fa fa-search"></i>Export Excel
           							</button>
           							</security:authorize> 
           							 
						           
    <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"></i>Reset
						           </button>
         						 </div>
        						 </div>
       					</div>
         				<br>
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid">
									<table id="generalLedgerGrid"></table>
									<div id="generalLedgerPage"></div>
								</div>
							</div>
         				</div>	
					     			<a id="auditReport" style="display: none"
								ng-href={{trialbalancecons.filePath}} download={{trialbalancecons.fileName}}></a>

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>