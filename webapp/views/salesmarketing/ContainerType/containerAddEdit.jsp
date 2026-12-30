<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
<!-- 		<div class="panel-heading panel-heading-form font-bold">
 -->		<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-10">
				<li><a>Master</a></li>
				<li><a x-ui-sref="app.salesmarketing">General</a></li>
				<li><a x-ui-sref="app.salesmarketing.containerType">Container
						Type</a></li>
				<li><a x-ui-sref="app.salesmarketing.containerType.add">
						Add/Edit</a></li>
			</ol> -->
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body">

							<section widget-grid id="widget-grid">
								<div class="row">
									<article class="col-sm-12">

										<div class="panel-body">
											<form class="form-horizontal" name="containerAddEditForm"
												ng-submit="save(containerAddEditForm,containerAddEditData,containerAddEditValidateData)"
												novalidate>
												<div class="row">
													<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
														<fieldset>



															<div class="form-group">
																<label class="col-md-4 control-label">Container
																	Type <span style="color: red;"> *</span>
																</label>
																<div class="col-md-5"
																	ng-class="{'show-error':containerAddEditForm.container_type.$error.required && submitted }">
																	<input type="text" class="form-control input-sm"
																		name="container_type"
																		ng-model="containerAddEditData.container_type"
																		required>
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label">Group ID <span
																	style="color: red;"> *</span>
																</label>
																<div class="col-md-5"
																	ng-class="{'show-error':containerAddEditForm.group_id.$error.required && submitted }">
																	<input type="text" class="form-control input-sm"
																		name="group_id" ng-pattern="/^[0-9]*$/"
																		ng-model="containerAddEditData.group_id" required>
																		<span class="help-block text-danger"
																		      ng-show="containerAddEditForm.group_id.$error.pattern && submitted">
																		      Group ID must be a number
																		</span>
																																				
																</div>
															</div>
															<div class="form-group">
																<label class="col-md-4 control-label">Description<span
																	style="color: red;"></span></label>
																<div class="col-md-5">
																	<textarea rows="5" cols="35" name="description"
																		ng-model="containerAddEditData.description"></textarea>
																</div>
															</div>

														</fieldset>
													</div>
												</div>
												<div class="form-actions">
													<div class="row">
														<div class="col-md-12">
															<button class="btn btn-success"
																ng-if="!containerAddEditValidateData.isEdit"
																type="submit">
																<i class="fa fa-save"></i> Save
															</button>
															<button class="btn btn-success"
																ng-if="containerAddEditValidateData.isEdit"
																type="submit">
																<i class="fa fa-save"></i> Update
															</button>
															<button class="btn btn-info" type="button"
																ng-click="reset()">
																<i class="fa fa-undo"></i> Reset
															</button>
															<button class="btn btn-danger" ng-click="cancelb()"
																type="button">
																<i class="fa fa-close"></i> Cancel
															</button>
														</div>
													</div>
												</div>
											</form>
										</div>
									</article>
								</div>
							</section>
						</div>
				</div>
		</div>