<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="dfdocumentForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="dfdocument.sector"
										id="sector" ng-model="dfdocument.sector" name="sector"
										friendly-name="Service" form-name="dfdocumentForm"
										validation="required"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="customerList" property="dfdocument.customer"
										id="customer" ng-model="dfdocument.customer" name="customer"
										friendly-name="Customer" form-name="dfdocumentForm"
										validation="required"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Contract Type</label>
								<div class="col-md-7">
									<selectivity list="contractList"
										property="dfdocument.contractType" id="contractType"
										ng-model="dfdocument.contractType" name="contractType"
										form-name="dfdocumentForm" validation="required"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Ports</label>
								<div class="col-md-7">
									<!-- <selectivity list="portList" property="dfdocument.port"
										id="port" ng-model="dfdocument.port" name="port"></selectivity> -->
										<!-- <select id="port" multiple name="port"
									ng-model="dfdocument.port" property="dfdocument.port"
									ng-options="option.id as option.text for option in polList"
									data-dropdownmultiselect> -->
									
									
									<select ng-model="dfdocument.port" multiple="multiple" id="portsDropdown"
								name="ports"
								ng-options="option.id as option.text for option in polList" >
							</select>
			
								</select>
								</div>
							</div>

						</fieldset>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">BSA TEU</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="number" class="form-control text-right"
										name="bsateu" id="bsateu" ng-model="dfdocument.bsateu" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">BSA WGT (MT / TEU)</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="number" class="form-control text-right"
										name="bsawgt" id="bsawgt" ng-model="dfdocument.bsawgt" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Base Rate (USD /
									TEU)</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="number" class="form-control text-right"
										name="bsarate" id="bsarate" ng-model="dfdocument.bsarate" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Duration (mth)</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control text-right"
										name="number" id="durationMonth"
										ng-model="dfdocument.durationMonth" />
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">
									<div class='input-group date datetimepick'>
										<ng-bs3-datepicker data-ng-model="dfdocument.effectivefrom"
											id="effectivefrom" name="effectivefrom"
											friendly-name="Vallid From date" />
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">End on</label>
								<div class="col-md-7 inputGroupContainer">
									<ng-bs3-datepicker data-ng-model="dfdocument.endon" id="endon"
										name="endon" friendly-name="Vallid From date" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Termination (days)</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control text-right"
										name="durationDays" id="durationDays"
										ng-model="dfdocument.durationDays" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control text-left"
										name="remarks" id="remarks" ng-model="dfdocument.remarks" />

								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Shipping term</label>
								<div class="col-md-7">
									<selectivity list="termsofshipmentList"
										property="dfdocument.shippment" id="shippment"
										ng-model="dfdocument.shippment" name="shippment"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>

					<div class="col-sm-6 col-md-3 col-lg-6">
						<label class="col-md-2 control-label">File Upload</label>
						<div class="col-md-6">
							<div class="input-group">
								<input type="file" class="form-control btn-primary"
									name="excelfile" ng-model="excelfile"
									onchange="angular.element(this).scope().uploadFile(this)" /> <span
									class="input-group-btn ">
									<button class="btn btn-info input-sm" type="button"
										ng-click="adduploadfiles()" data-toggle="tooltip"
										title="Add File" form-name="dfdocument">
										<i class="fa fa-plus"></i>
									</button>
								</span>
							</div>
						</div>

						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class=""
								ng-repeat="($index,filelist) in dfdocument.fileList">
								<a id="tbnewExport{{$index}}" style="display: none"
									href="reportFile/DF_DOC/{{filelist.dfid}}/{{filelist.filename}}"
									download="{{filelist.filename}}"></a> {{$index+1}} ) <a
									href="reportFile/DF_DOC/{{filelist.dfid}}/{{filelist.filename}}"
									download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
								<br>
								<!-- <button class="btn btn-default input-sm" type="button"
									ng-if="!editdata"
									ng-click="deleteuploadfiles(filelist.filename,$index)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
								</button> -->


							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Type</label>
								<div class="col-md-7">
									<selectivity list="TypeList" property="dfdocument.dftype"
										id="dftype" ng-model="dfdocument.dftype" name="dftype"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

				</div>
			</form>
		</div>

		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="content">
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">

								<button class="btn btn-success" type="button" ng-if="!edit"
									ng-click="saveDF()">
									<i class="fa fa-save"></i>Save
								</button>

								<button class="btn btn-success" type="button" ng-if="edit"
									ng-click="update(dfdocumentForm,dfdocument)">
									<i class="fa fa-save"></i> Update
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
