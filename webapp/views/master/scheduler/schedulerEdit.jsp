<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="schedulerEditForm" role="form"
				novalidate method="post">


				<!-- Form fields container -->

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>


							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Scheduler Id : <span
									style="color: red;"></span>
								</label>
								<div class="col-md-4 control-label text-left">
									<label>{{schedulerInfo.schedId}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Task Name : <span
									style="color: red;"></span>
								</label>
								<div class="col-md-5 control-label text-left">
									<span>{{schedulerInfo.taskName}}</span>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Last Runtime : <span style="color: red;"></span>
								</label>
								<div class="col-md-5 control-label text-left">
									<span>{{schedulerInfo.lastRunTime == '' || schedulerInfo.lastRunTime == null ? 'Not Available' : schedulerInfo.lastRunTime}}</span>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Next Runtime : <span 
									style="color: red;"></span></label>
								<div class="col-md-5 control-label text-left">
									<span>{{schedulerInfo.nextRunTime == '' || schedulerInfo.nextRunTime == null ? 'Not Available' : schedulerInfo.nextRunTime}}</span>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Scheduler Package <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5"
									ng-class="{'show-error':schedulerInfo.packageName.$error.required && submitted }">
									<input type="text" class="text-left form-control input-sm"
										ng-model="schedulerInfo.packageName" name="schedulerPackage"
										typeahead_min_length="1" validation="required"
										friendly-name=" Scheduler Package">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Scheduler Method <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5"
									ng-class="{'show-error':schedulerInfo.methodName.$error.required && submitted }">
									<input type="text" class="text-left form-control input-sm"
										ng-model="schedulerInfo.methodName" name="schedulerPackage"
										typeahead_min_length="1" validation="required"
										friendly-name=" Scheduler Package">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> ON/OFF : <span
									style="color: red;"></span></label>
								<div class="col-md-5">
									<input type="radio" id="schedulerOn" class="form-check-input"
										name="schedulerOnOff" value="true"
										ng-model="schedulerInfo.schedulerOnOff"
										ng-checked="schedulerInfo.schedulerOnOff == true"
										form-name="schedulerEditForm" validation="required">
									ON <span>&nbsp;&nbsp;&nbsp;&nbsp;</span> <input type="radio"
										id="schedulerOff" class="form-check-input ms-3"
										name="schedulerOnOff" value="false"
										ng-model="schedulerInfo.schedulerOnOff"
										ng-checked="schedulerInfo.schedulerOnOff == false"
										form-name="schedulerEditForm" validation="required">
									OFF
								</div>
							</div>
							

							<div class="form-group">
								<label class="col-md-4 control-label font-bold"> Posting : <span
									style="color: red;"></span></label>
								<div class="col-md-5">
									<input type="checkbox" id="posting" class="form-check-input"
										name="posting" property="schedulerInfo.posting"
										ng-model="schedulerInfo.posting"
										form-name="schedulerEditForm" validation="required" value="schedulerInfo.posting">
								</div>
							</div>


						</fieldset>
					</div>
				</div>


				<!-- Buttons holder -->

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">

							<!-- Button for Update -->

							<button class="btn btn-success" type="button"
								ng-click="updateScheduler(schedulerInfo)">
								<i class="fa fa-save"></i> Update
							</button>

							<!-- Button for Cancel -->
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
