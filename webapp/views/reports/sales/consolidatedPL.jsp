<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<style>
.level_class2{
	background:#6ca5ee ;
	color: #fff;
	font-size:15px;
	font-weight:bold;
}
.level_class1,.level_class1:hover{
background: #e58b90 ;
	color: #fff;
	font-size:15px;
	font-weight:bold;	
}
.level_class3{
background: #79c07c ;
	color: #fff;
	font-size:15px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
 			<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Consolidated P&L</a></li>
			</ol>
		</div>
<%--   				<%@include file="/views/layout/panel-header-form.jsp"%>
 --%>  				<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
    			<div class="row">
					     
					     	<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
								<input type="hidden" id="companyCode" value="${user.companyCode}">
									<div class="form-group">
										<label class="col-md-5 control-label"> Year
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											
											 <select id="year" multiple="multiple" name="multiselect[]" ng-model="trialBalance.yearList"
											 ng-options="option.id as option.text for option in yearList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in yearList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
					     	<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
								<input type="hidden" id="companyCode" value="${user.companyCode}">
									<div class="form-group">
										<label class="col-md-5 control-label"> Month
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											 <select id="month" multiple="multiple" name="multiselect[]" ng-model="trialBalance.monthList"
											 ng-options="option.id as option.text for option in monthList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in monthList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
						</div>
						
						<!-- Form Action -->
						<a id="PLExport" stype="display:none"
						href="filePath/ConsolidatedProfitAndLoss.xls"
						download="ConsolidatedProfitAndLoss.xls"></a>
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						          <security:authorize access="hasRole('${form_code}_${view}')">
           							  <button class="btn btn-primary" ng-click="exportPLExcel()">
            			<i class="fa fa-search"></i>Export Excel
           				</button>
           							</security:authorize>
           						
           						
						           <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"> </i>Reset
						           </button>
         						 </div>
        						 </div>
       					</div>
         				<br>
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid">
									<table id="trialBalanceGrid"></table>
									<div id="trialBalancePage"></div>
								</div>
							</div>
         				</div>	
					     	

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>