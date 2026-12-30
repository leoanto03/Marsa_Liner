<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">

	<div class="panel panel-default panel-default-form">

		<form class="form-horizontal" name="disputeForm" novalidate
			method="POST">

			<div class="panel-heading font-bold">Dispute Correction</div>
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">


					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>



							<div class="form-group">
								<label class="col-md-5 control-label vessel-text">
									Department</label>
								<div class="col-md-6">
									<selectivity list="departmentList" name="department"
										property="objsoa.department" id="department"
										object="department"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>
					
					
				<!-- 	<div class="col-sm-12 col-md-3 col-lg-3 " ng-if="isCA">
						<fieldset>



							<div class="form-group">
								<label class="col-md-5 control-label vessel-text">
									CA number</label>
								<div class="col-md-6">
									<selectivity list="CaNumList" name="caNum"
										property="objsoa.caNum" id="caNum"
										object="caNum"></selectivity>
								</div>
							</div>


						</fieldset>
					</div> -->
					







					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>





							<div class="form-group">
								<label class="col-md-5 control-label vessel-text">
									Invoice Type<span style="color: red;">*</span>
								</label>
								<div class="col-md-6">

									<selectivity list="invoiceTypeList" validation="required"
										name="invoiceType" friendly-name="invoiceType"
										form-name="disputeForm" ng-model="objsoa.invoiceType"
										property="objsoa.invoiceType" id="invoiceType"
										object="invoiceType"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label vessel-text">
									Invoice Number<span style="color: red;">*</span>
								</label>
								<div class="col-md-6" ng-if="invHide">
									<selectivity list="test" validation="required"
										friendly-name="invoiceNumber" form-name="disputeForm"
										name="invoiceNumber" property="objsoa.invoiceNumber"
										id="invoiceId" ng-model="objsoa.invoiceNumber"
										object="invoiceNumber"></selectivity>
								</div>

								<div class="col-md-6" ng-if="!invHide">
									<div id="invoiceNumber"
										class="selectivity-input example-input selectivity-slot invoiceNumber">
										<input type="text" name="invoiceNumber" 
											nextvalue="invoiceNumber" ng-model="objsoa.invoiceNumber"
											class="input-sm selectivity-single-select-input"
											friendly-name="Invoice Number">
									</div>



								</div>


							</div>
						</fieldset>
					</div>




					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">CN Type</label>
								<div class="col-md-6">
									<selectivity list="cnTypeList" property="objsoa.cnType"
										id="cnType" object="cnType"></selectivity>
								</div>
							</div>

						</fieldset>

					</div>
					
					
						<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">File Upload</label>
								<div class="col-md-6">
									<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />

											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label"></label>
							<div class="col-md-6 ">
									<div class="" ng-repeat="(tIndex, filelist) in objsoa.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="/filepath/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.disputeCode !=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.disputeCode==''">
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
				
					<div class="form-group"></div>
					<div class="form-group">
						<div class="col-md-12">
							<button class="btn btn-success" ng-click="view()" type="button"
								style="margin-left: 51%;"><i class="fa fa-eye" ></i> View</button>

							<!-- <button class="btn btn-success" ng-click="reset()" type="button">Reset</button> -->
						</div>
						<div class="form-group"></div>
					</div>

				</div>
			</div>

		</form>
	</div>
	<div class="row m-t-sm"></div>
	<div class="row m-t-sm"></div>

	<div class="panel-body float-left padding-0"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="table-responsive">

			<table id="dt_basic"
				class="table table-striped table-bordered table-hover dataTable no-footer"
				width="100%" role="grid" aria-describedby="dt_basic_info">
				<thead class="dataTables-Main-Head">
					<tr role="row">
						<!-- <th class="width_1"></th> -->
						<th class="sorting width_7">Customer</th>
						<th class="sorting width_7">Payer</th>
						<th class="sorting width_7">Transaction No</th>
						<th class="sorting width_14">Transaction Date</th>
						<th class="sorting width_7">Total Amount(USD)</th>
						<th class="sorting width_7">Voyage</th>
						<th class="sorting width_7">POL</th>
						<th class="sorting width_7">POD</th>
						<th class="sorting width_7">CA Number</th>
						<th class="sorting width_7">Sailing Date</th>
						<th class="sorting width_7">Ageing Days</th>
						<th class="sorting width_7">Pending Days</th>
						<th class="sorting width_18">Query</th>
					</tr>
				</thead>
				<tbody class="dataTables-Main-Body">
					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
						ng-repeat="(trIndex, objTranslationItem) in outStandingList1">
						<!-- <td><label class="i-checks m-b-none"> <input
								type="checkbox" ng-model="objTranslationItem.select"
								id="select{{trIndex}}""><i></i></label></td> -->

						<td><span tooltip="{{objTranslationItem.customer}}"
							class="tool-tip-span" ng-bind="objTranslationItem.customer"></span>
						</td>
						<td><span tooltip="{{objTranslationItem.payer}}"
							class="tool-tip-span" ng-bind="objTranslationItem.payer"></span>
						</td>

						<td><span tooltip="{{objTranslationItem.transactionNo}}"
							class="tool-tip-span" ng-bind="objTranslationItem.transactionNo"></span>
						</td>
						<td><span tooltip="{{objTranslationItem.transactionDate}}"
							class="tool-tip-span"
							ng-bind="objTranslationItem.transactionDate"></span></td>
						<td align="right"><span
							tooltip="{{objTranslationItem.bcAmount}}" class="tool-tip-span"
							ng-bind="objTranslationItem.bcAmount"></span></td>
						<td><span tooltip="{{objTranslationItem.voyageCode}}"
							class="tool-tip-span" ng-bind="objTranslationItem.voyageCode"></span>
						</td>
						<td><span tooltip="{{objTranslationItem.POL}}"
							class="tool-tip-span" ng-bind="objTranslationItem.pol"></span></td>
						<td><span tooltip="{{objTranslationItem.POD}}"
							class="tool-tip-span" ng-bind="objTranslationItem.pod"></span></td>
						<td><span tooltip="{{objTranslationItem.canumber}}"
							class="tool-tip-span" ng-bind="objTranslationItem.canumber"></span></td>	
							
						<td><span tooltip="{{objTranslationItem.sailingDate}}"
							class="tool-tip-span" ng-bind="objTranslationItem.sailingDate"></span>
						</td>
						<td align="right"><span
							tooltip="{{objTranslationItem.ageInDays}}" class="tool-tip-span"
							ng-bind="objTranslationItem.ageInDays"></span></td>
							
							<td style="color: red;"
									ng-if="objTranslationItem.pendingDays.toString()">{{objTranslationItem.pendingDays}}</td>
								<!-- <td style="color: red;"
									ng-if="objTranslationItem.pendingDays.toString().length==2  && objTranslationItem.pendingDaysFlag =='N'">{{objTranslationItem.pendingDays}}</td>
								<td style="color: red;"
									ng-if="objTranslationItem.pendingDays.toString().length==1  && objTranslationItem.pendingDaysFlag=='N'">0{{objTranslationItem.pendingDays}}</td>

								<td style="color: forestgreen;"
									ng-if="objTranslationItem.pendingDays.toString().length==2  && objTranslationItem.pendingDaysFlag=='Y'">{{objTranslationItem.pendingDays}}</td>
								<td style="color: forestgreen;"
									ng-if="objTranslationItem.pendingDays.toString().length==1  && objTranslationItem.pendingDaysFlag=='Y'">0{{objTranslationItem.pendingDays}}</td> -->

								<!-- <td style="color: forestgreen;"
						<td align="left">
							<!-- <input type="text"
							class="form-control input-sm text-right" name="query"
							id="query{{trIndex}}" ng-model="objTranslationItem.query"> --><td> <textarea
								class="form-control input-sm text-left"
								ng-model="objTranslationItem.query" id="query{{trIndex}}"
								rows="2" name="query" class="form-control"></textarea>
						</td>

<td>
						</td>

					</tr>
				</tbody>
			</table>
		</div>



		<div class="form-actions">
			<div class="row">





				<div class="col-md-12">
					<button class="btn btn-success"
						ng-click="sendSOA(disputeForm,rowCollection)" type="button"><i class="fa fa-envelope"> </i> Send
						Mail</button>

					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>



			</div>
		</div>

	</div>
	</form>
</div>










