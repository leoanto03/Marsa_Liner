<style>
.field_set {
	border-color: #606060;
	border-style: solid;
}

.setBorder {
	border-style: solid;
	border-width: 1px;
}

/* a:link {
	//color: #200000;
} */
/* a:link {
	text-decoration: none;
} */
a:visited {
	text-decoration: none;
}

.displaynone {
	display: none;
}

.displayblock {
	display: inline-block;
}
/* .nav>li>a {
    position: relative;
    display: block;
    padding: 14px 10px;
} */
a:hover {
	text-decoration: underline;
}

.ngdialog-content {
	background: #fff !important;
}

.tab-head {
	background: dodgerblue !important;
	color: black;
}

div#dependVisa1>ul {
	margin-left: -43% !important;
}

div#dependVisa>ul {
	margin-top: -75% !important;
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<!--  <tab heading="{{tabs[0].title}}" class="tab-head"
				active="tabs[0].active" ng-click="setInActive(0);"> -->
			<form class="form-horizontal" name="territoryForm" id="profileForm"
				novalidate method="post" ng-init="setForm(this);">
				<div class="row" >
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<label class="col-md-4 control-label">Territory Code <span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" validation="required" disabled="true">
								</div>
							</div>
						
							<div class="form-group ">
									<label class="col-md-4 control-label">Territory Sales Head  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="employeeList"
											property="territory.territoryHead"
											ng-model="territory.territoryHead"
											 
											friendly-name="Territory Salse Head" name="Territory Head"
											form-name="territoryForm"  disabled="true"></selectivity>

									</div>
								</div>
								
								<div class="form-group">
								<label class="col-md-4 control-label">Description <span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<textarea class="form-control input-sm" 
									property="territory.description" ng-model="territory.description"
									name="description" friendly-name="description" rows="2" validation="required" disabled="true"></textarea>
								</div>
							</div>	
							
							<div class="form-group">
								<label class="col-md-4 control-label">Created By</label>
								<div class="col-md-5 inputGroupContainer">
									
										<input type="text" class="form-control input-sm" 
									property="territory.created_by" ng-model="territory.created_by"
									name="created_by" friendly-name="created_by" rows="1" validation="required" disabled="true">
								</div>
							</div>	
							
							<div class="form-group">
								<label class="col-md-4 control-label">Created Date</label>
								<div class="col-md-5 inputGroupContainer">
									
										<input type="text" class="form-control input-sm" 
									property="territory.created_date" ng-model="territory.created_date"
									name="created_date" friendly-name="created_date" rows="1" validation="required" disabled="true">
								</div>
							</div>								
										
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">

							<fieldset>
								
								<div class="form-group ">
									<label class="col-md-4 control-label">Region  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="regionlist"
											property="territory.region"
											ng-model="territory.region"
											 
											friendly-name="region" name="region"
											form-name="territoryForm" validation="required" disabled="true"></selectivity>

									</div>
								</div>
								
								
								
							
								<div class="form-group ">
									<label class="col-md-4 control-label">Territory Sales Person  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="employeeList"
											property="territory.territoryPerson"
											ng-model="territory.territoryPerson"
											 
											friendly-name="Territory Salse Head" name="Territory Head"
											form-name="territoryForm"  disabled="true"></selectivity>

									</div>
								</div>
								
							<div class="form-group">
								<label class="col-md-4 control-label">Modified By</label>
								<div class="col-md-5 inputGroupContainer">
									
										<input type="text" class="form-control input-sm" 
									property="territory.modified_by" ng-model="territory.modified_by"
									name="modified_by" friendly-name="modified_by" rows="1" validation="required" disabled="true">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Modified Date</label>
								<div class="col-md-5 inputGroupContainer">
									
										<input type="text" class="form-control input-sm" 
									property="territory.modified_date" ng-model="territory.modified_date"
									name="modified_date" friendly-name="modified_date" rows="1" validation="required" disabled="true">
								</div>
							</div>
							
							</fieldset>
						</div>
					</div>
				</div>
				
				<div class="form-actions-tab">
					<div class="row" align="center">
						<div class="col-md-12">
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
			
</div>
</div>
</div>
		