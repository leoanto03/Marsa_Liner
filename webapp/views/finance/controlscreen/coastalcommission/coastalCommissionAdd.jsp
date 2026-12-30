<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="coastalCommissionAddForm"
					role="form" novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel Code <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="vesselList"
											ng-model="coastalCommission.vesselCode"
											property="coastalCommission.vesselCode" id="vessel_code"
											object="vesselCode" name="vessel_code" validation="required"
											friendly-name="vesselCode"
											form-name="coastalCommissionAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage Code <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<select ng-model="coastalCommission.voyageObj"
											multiple="multiple" id="voyage_code" name="voyage_code"
											ng-options="option.id as option.text for option in voyageList"></select>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> File Upload <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />
											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-disabled="coastalCommission.addblock"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group">
									<div class="col-md-9">
										<div class=""
											ng-repeat="(tIndex, filelist) in coastalCommission.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											<div ng-if="filelist.invoiceno!=''"
												style="padding-left: 368px;">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div ng-if="filelist.invoiceno==''"
												style="padding-left: 368px;">
												{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(filelist.filename)"
													data-toggle="tooltip" title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" type="submit"
									data-ng-click="validate(coastalCommissionAddForm, coastalCommission, coastalCommissionValidateData)"
									type="submit">
									<i class="fa fa-save"></i> Get Provision
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<button class="btn btn-info" type="button" ng-click="reset()">
									<i class="fa fa-undo"></i> Reset
								</button>
							</div>
						</div>
					</div>
					<br>
				</form>
			</div>
			<div class="panel-body float-left padding-0"
				ng-if="coastalCommissionDetails" st-table="displayedCollection"
				st-safe-src="rowCollection">
				<div class="table-responsive">
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="sorting width_8 text-center padding-both-side-5"
									st-sort="Supplier">Voyage Code</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="DueDt">Port Code</th>
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="PartyInvno">Port Sequence</th>
								<th class="sorting width_7 text-center padding-both-side-8"
									st-sort="PartyInvDt">Pod Code</th>
								<th class="sorting width_6 text-center padding-both-side-5"
									st-sort="InvNo">Pod Sequence</th>
								<th class="sorting width_6 text-center padding-both-side-8"
									st-sort="InvDt">Journal No</th>
								<th class="sorting width_6 text-center padding-both-side-5">Provision
									Amount</th>
								<th class="sorting width_6 text-center padding-both-side-5">Actual
									Amount</th>
							</tr>

						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objCoastalCommissionItem) in displayedCollection">
								<td tooltip="{{objCoastalCommissionItem.voyageCodeDtl}}"
									class="width_8 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.voyageCodeDtl"></td>
								<td tooltip="{{objCoastalCommissionItem.portCodeDtl}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.portCodeDtl"></td>
								<td tooltip="{{objCoastalCommissionItem.portSeqDtl}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.portSeqDtl"></td>
								<td tooltip="{{objCoastalCommissionItem.podCodeDtl}}"
									class="width_7 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.podCodeDtl"></td>
								<td tooltip="{{objCoastalCommissionItem.podSeqDtl}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.podSeqDtl"></td>
								<td tooltip="{{objCoastalCommissionItem.journalNo}}"
									class="width_6 text-center tool-tip-span padding-both-side-2"
									ng-bind="objCoastalCommissionItem.journalNo"></td>
								<td tooltip="{{objCoastalCommissionItem.provisionAmount}}"
									class="width_6 text-center tool-tip-span"
									ng-bind="objCoastalCommissionItem.provisionAmount"></td>
								<td class="width_6"><input type="text"
									class="form-control input-sm input-remarks padding-both-side-2"
									name="actualAmount{{trIndex}}" id="actualAmount{{trIndex}}"
									ng-model="objCoastalCommissionItem.actualAmount"
									ng-keyup="calculateActualAmount(objCoastalCommissionItem,objCoastalCommissionItem.actualAmount)"></td>

							</tr>
						</tbody>
					</table>
					<br>
					<div class="padding-right-5">
						<div class="col-md-6"></div>
						<div class="col-md-6">
							<div class="form-group">
								<div class="col-md-3"></div>
								<div class="col-md-3">
									<label class="col-md-6 control-label ">Total </label>
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalProvisionAmount" readonly
										name="Provision Total" placeholder="0.0">
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalActualAmount" readonly name="Actual Total"
										placeholder="0.0">
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${approve}')">
								<button class="btn btn-success" type="submit"
									data-ng-click="approveProvision(displayedCollection)"
									type="submit">
									<i class="fa fa-save"></i> Approve
								</button>
							</security:authorize>
							<button class="btn btn-danger" ng-click="cancel()" type="button">Cancel</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>