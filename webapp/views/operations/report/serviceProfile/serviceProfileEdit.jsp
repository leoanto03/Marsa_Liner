<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="serviceProfileForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-6">
						<fieldset>
<div class="form-group">
	<label class="col-md-4 control-label">Service<span style="color: red;"></span></label>
	<div class="col-md-6">
		<input type="text" class="form-control input-sm" name="service"
			ng-model="serviceProfileData.service" ng-readonly="isEditMode">
	</div>
</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Frequency</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="frequency" ng-model="serviceProfileData.frequency">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">MARSALINER Own or JV</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="gfsOwnOrJv" ng-model="serviceProfileData.gfsOwnOrJv">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Vessel Operator</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="vesselOperator"
										ng-model="serviceProfileData.vesselOperator">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">No. of Vessels</label>
								<div class="col-md-6">
									<input type="number" class="form-control input-sm"
										name="noOfVessels" ng-model="serviceProfileData.noOfVessels">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Vessels</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="vessels"
										ng-model="serviceProfileData.vessels">
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Nominal Capacity</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="nominalCapacity"
										ng-model="serviceProfileData.nominalCapacity">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Effective Capacity
									TEU</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="effectiveCapacityTeu"
										ng-model="serviceProfileData.effectiveCapacityTeu">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Port Rotation</label>
								<div class="col-md-6">
									<textarea class="form-control input-sm" name="portRotation"
										ng-model="serviceProfileData.portRotation"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">File Upload</label>
								<div class="col-md-6">
									<div class="input-group">
										<input type="file" class="form-control btn-primary"
											name="excelfile" ng-model="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" >
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>
							</div>

							<div class="col-sm-12 col-md-12 col-lg-12c">
								<div class=""
									ng-repeat="($index,filelist) in serviceProfileData.fileList">
									<a id="tbnewExport{{$index}}" style="display: none"
										href="reportFile/ServiceProfile/{{filelist.sectorCode}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}} ) <a
										href="reportFile/ServiceProfile/{{filelist.sectorCode}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

									 <button class="btn btn-default input-sm" type="button"
										ng-if="!editdata"
										ng-click="deleteuploadfiles(serviceProfileData.service,filelist.filename,$index)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
									</button> 
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!-- Update Button (Edit Mode) -->
							<button class="btn btn-success" type="button" ng-if="isEditMode"
								ng-click="update(serviceProfileData)">
								<i class="fa fa-save"></i> Update
							</button>

							<!-- Save Button (Add Mode) -->
							<button class="btn btn-success" type="button" ng-if="!isEditMode"
								ng-click="save(serviceProfileData)">
								<i class="fa fa-save"></i> Save
							</button>

							<!-- Reset Button (Only in Edit Mode) -->
							<button type="button" class="btn btn-info" ng-if="isEditMode"
								ng-click="Reset()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<!-- Cancel Button (Common) -->
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
