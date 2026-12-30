<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="changeLogForm" class="form-horizontal" novalidate>

				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Date</label>
								<div class="col-md-7">
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="date1from">
											<input type="text" class="form-control input-sm"
												name="date1" id="date1" ng-model="changelog.date1"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Module<span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="moduleList" property="changelog.module"
										id="module_id" ng-model="changelog.module"
										name="module_id" friendly-name="Module"
										validation="required" form-name="changeLogForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Ref. Mail/Skype</label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm" name="reference"
										ng-model="changelog.reference">
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Release Date</label>
								<div class="col-md-7">
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="releaseOn">
											<input type="text" class="form-control input-sm"
												name="release" id="release" ng-model="changelog.release"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Description</label>
								<div class="col-md-7">
									<textarea ng-model="changelog.description" id="description" rows="2"
										class="form-control"></textarea>
								</div>
							</div>
						</fieldset>
					</div>

				</div>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control btn-primary" multiple
											class="form-control input-sm" name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">Upload</button>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class=""
							ng-repeat="link in changelog.files  track by $index">
							<a id="tbnewExport{{$index}}" style="display: none"
								href="{{filePathdata}}/{{link}}" download="{{link}}"></a>
							<div>
								<!-- ng-if="filelist.quotation!=''" -->
								{{$index+1}} ) <a ng-click="downloadNewFile($index)"
									style="color: green">{{link}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(link)" data-toggle="tooltip"
									title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="save()">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="update()">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>