<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="managestackForm" method="post"
				novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group" style="margin-left: -5%;">
									<label class="col-md-4 control-label">Stack Name<span
										style="color: red;">*</span></label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm"
											id="stackName" name="stackName"
											ng-blur="checkItemName(managestack.stackName)"
											ng-model="managestack.stackName" validation="required"
											style="text-transform: uppercase" friendly-name="Stack Name"
											form-name="managestackForm" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group" style="margin-left: -50%;">
									<label class="col-md-4 control-label">Active</label>
									<div class="col-md-8"
										style="display: flex; flex-direction: row;">
										<div class="radio radio-inline" style="padding-left: 0px;">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="managestack.active"
												ng-disabled="disabled" value="Y" name="attachFileGroup"
												checked="checked"> <i></i> YES
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="managestack.active"
												ng-disabled="disabled" value="N" name="attachFileGroup"
												checked="checked"> <i></i> NO
											</label>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<!-- /col-sm-12 -->
					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Stack Description
								</label>
								<div class="col-md-5">
									<textarea ng-model="managestack.stackDescription"
										name="stackDescription"
										class="custom-scroll width_100 resize-none" rows="3">
		          						</textarea>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="edit"
								data-ng-click="validate(managestackForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-info" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>