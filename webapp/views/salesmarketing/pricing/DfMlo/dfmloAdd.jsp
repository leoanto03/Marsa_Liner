<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="DgMloForm" role="form">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>


							<div class="table-responsive clear">
							
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_1"></th>
											<th colspan=1 class="width_13 text-center">MLO<span
												style="color: red;">*</span></th>
											<th colspan=1 class="width_13 text-center">Sector<span
												style="color: red;">*</span></th>
											<th colspan=1 class="width_5 text-center">Start Port<span
												style="color: red;">*</span></th>
										</tr>
									</thead>
									<tbody ng-repeat="(trIndex, row) in dgMloData.dgMloDetail">
										<tr>
											<td><label class="i-checks m-b-none"> <input
													type="checkbox" ng-model="row.select"><i></i></label></td>


											<td><selectivity list="mloList"
													property="row.customerName" id="customerName{{trIndex}}"
													ng-model="row.customerName" name="customerName{{trIndex}}"
													validation="required"
													friendly-name="{{ 'Row' + $index + '(CustomerName)'}}"
													form-name="DgMloForm"></selectivity></td>

											<td><selectivity list="sectorList" property="row.sector"
													id="sector{{trIndex}}" ng-model="row.sector"
													name="sector{{trIndex}}" validation="required"
													friendly-name="{{ 'Row' + $index + '(Sector)'}}"
													form-name="DgMloForm"></selectivity></td>

											<td><selectivity list="portList" property="row.port"
													id="port{{trIndex}}" ng-model="row.port"
													name="port{{trIndex}}" validation="required"
													friendly-name="{{ 'Row' + $index + '(Port)'}}"
													form-name="DgMloForm"></selectivity></td>

										</tr>
									</tbody>
								</table>
								<div class="padding-right-5">
									<div class="col-md-4">
										<button ng-click="addRow(dgMloData.dgMloDetail)"
											class="btn btn-sm btn-info" tooltip="Add Row" type="button">
											<i class="fa fa-plus"></i>
										</button>
										<button ng-click="removeRow(dgMloData.dgMloDetail)"
											class="btn btn-sm btn-danger" type="button" tooltip="Delete">
											<i class="fa  fa-trash-o"></i>
										</button>
									</div>
								</div>
							
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!edit"
								ng-click="save(DgMloForm,dgMloData)">
								<i class="fa fa-save"></i> Save
							</button>

							<button class="btn btn-success" type="button" ng-if="edit"
								ng-click="update(DgMloForm,dgMloData)">
								<i class="fa fa-save"></i> Update
							</button>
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