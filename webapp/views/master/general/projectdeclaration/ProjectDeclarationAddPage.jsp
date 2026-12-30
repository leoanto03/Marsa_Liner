<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Master</a></li>
				<li><a x-ui-sref="app.finance.controlscreen">General</a></li>
				<li><a x-ui-sref="app.finance.controlscreen.assetmaster">Project Declaration </a></li>
				<li><a>Add</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="ProjectDeclarationForm"  novalidate method="post"> 
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Project Name<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="projectname" ng-model="ProjectDeclarationData.projectname" validation="required" friendly-name="Project Name">
								</div>
							</div>          
							<div class="form-group">
								<label class="col-md-4 control-label">Objective/Target<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="objective" ng-model="ProjectDeclarationData.objective" validation="required" friendly-name="Objective/Target">		</div>
							</div>	                               		 									        
						</fieldset>
					</div>    
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>     					  
						<div class="form-group">
								<label class="col-md-4 control-label">Project Co_ordination<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="projectcoordination" ng-model="ProjectDeclarationData.projectcoordination" validation="required" friendly-name="Project Co_ordination">
								</div>
							</div>
							<div class="form-group">
       							<label class="col-md-4 control-label">Transaction Allocation<span style="color: red;">*</span></label>
		      				    <div class="col-md-5 inputGroupContainer">
									<selectivity  list="acctheadList" property="ProjectDeclarationData.acctheadcode" ng-model="ProjectDeclarationData.acctheadcode" name="acctheadcode" id="acctheadcode" form-name="ProjectDeclarationForm" validation="required" friendly-name="Transaction Allocation"></selectivity>	
								</div>
							</div>  
				        </fieldset>
					</div>
				</div>
				<br>   
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">      
							<button ng-model="add" class="btn btn-success" type="button" ng-if="!ProjectDeclarationData.edit" ng-click="save(ProjectDeclarationForm,ProjectDeclarationData)">
								<i class="fa fa-save"></i>Save
							</button>      
							<button class="btn btn-success" ng-if="ProjectDeclarationData.edit"  type="button" ng-click="update(ProjectDeclarationForm,ProjectDeclarationData)"> 
								<i class="fa fa-save"></i>Update
							</button>         
							<button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i>Cancel
							</button>      
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
      
