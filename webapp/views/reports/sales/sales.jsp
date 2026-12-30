<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">

		<input type="hidden" value="${form_code}" id="form_code_id">
 <div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
   
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Sales</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<ul class="nav nav-tabs" role="tablist">
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('porttoport')"> PORT TO PORT</a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('mloporttoport')"> MLO PORT TO PORT </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('ratetues')">RATE VS TEUS</a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('tuesutil')"> TEUS </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('weightutil')"> WEIGHT </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('ewtuesutiliza')"> TEUS EW</a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('weightutilew')"> WEIGHT EW </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('custperform')"> CUSTOMER PERFORMANCE</a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('customerSupp')"> CUSTOMER SUPPORT </a></li>
			</ul>
			<div class="tab-content">
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'customerSupp'">
					<form name="salesReportcustsupportForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>CUSTOMER SUPPORT</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">COMPANY</label>
										<div class="col-md-7">
											<selectivity list="companyList" property="custSupCompany"
												id="custSupCompany_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="custSupYear"
												id="custSupYear_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="custSupRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="custSupData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'custperform'">
					<div class="page-header">
						<h4 class="text-center">
							<b>CUSTOMER PERFORMANCE</b>
						</h4>
					</div>
					<form name="customerPerformanceForm" class="form-horizontal"
						novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">COMPANY</label>
										<div class="col-md-7">
											<!-- <selectivity list="companyList" property="custPerCompany"
												id="custPerCompany_id"></selectivity> -->

											<selectivity list="companyList" property="custPerCompany"
												id="custPerCompany_id" name="custPerCompany_id"
												ng-model="custPerCompany" validation="required"
												friendly-name="YEAR" form-name="customerPerformanceForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">


											<selectivity list="yearList" property="custPerYear"
												id="custPerYear_id" name="custPerYear_id"
												ng-model="custPerYear" validation="required"
												friendly-name="YEAR" form-name="customerPerformanceForm"></selectivity>


										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="custPerRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="custPerData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'weightutilew'">
					<div class="page-header">
						<h4 class="text-center">
							<b>WEIGHT UTILIZATION EW</b>
						</h4>
					</div>
					<form name="ewweightUtilizaForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="ewweightutilVessel"
												id="ewweightutilvessel_id" name="ewweightutilVessel_id"
												ng-model="ewweightutilVessel" validation="required"
												friendly-name="VESSEL" form-name="ewweightUtilizaForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="ewweightutilYear"
												id="ewweightutilYear_id" name="ewweightutilYear_id"
												ng-model="ewweightutilYear" validation="required"
												friendly-name="YEAR" form-name="ewweightUtilizaForm"></selectivity>



										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">DIRECTION</label>
										<div class="col-md-7">
											<selectivity list="directionList"
												property="ewweightutildirection"
												id="ewweightutilDirection_id"
												name="ewweightutilDirection_id"
												ng-model="ewweightutildirection" validation="required"
												friendly-name="DIRECTION" form-name="ewweightUtilizaForm"></selectivity>





										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="ewweightutilRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="ewweightutilData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'ewtuesutiliza'">
					<div class="page-header">
						<h4 class="text-center">
							<b>TEUS UTILIZATION EW</b>
						</h4>
					</div>
					<form name="ewteusUtilizaForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="teusewutilVessel"
												id="weightutilVessel_id" name="teusewutilVessel_id"
												ng-model="teusewutilVessel" validation="required"
												friendly-name="VESSEL" form-name="ewteusUtilizaForm"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="teusewtutilYear"
												id="teusewtutilYear_id" name="teusewtutilYear_id"
												ng-model="teusewtutilYear" validation="required"
												friendly-name="YEAR" form-name="ewteusUtilizaForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">DIRECTION</label>
										<div class="col-md-7">
											<selectivity list="directionList"
												property="teusewtutildirection" id="teusewtutildirection_id"
												name="teusewutilDirection_id"
												ng-model="teusewtutildirection" validation="required"
												friendly-name="DIRECTION" form-name="ewteusUtilizaForm"></selectivity>




										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="teusEwutilRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="teusewtutilData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'weightutil'">
					<div class="page-header">
						<h4 class="text-center">
							<b>WEIGHT UTILIZATION</b>
						</h4>
					</div>
					<form name="weightutilForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">


											<selectivity list="vesselList" property="weightutilVessel"
												id="weightutilVessel_id" name="weightutilVessel_id"
												ng-model="weightutilVessel" validation="required"
												friendly-name="VESSEL" form-name="weightutilForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">


											<selectivity list="yearList" property="weightutilYear"
												id="weightutilYear_id" name="weightutilYearl_id"
												ng-model="weightutilYear" validation="required"
												friendly-name="YEAR" form-name="weightutilForm"></selectivity>


										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="weightutilRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="weightutilData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'tuesutil'">
					<div class="page-header">
						<h4 class="text-center">
							<b>TEUS UTILIZATION</b>
						</h4>
					</div>
					<form name="tuesutilForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">

							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="tuesutilVessel"
												id="tuesutilVessel_id" name="tuesutilVessel_id"
												ng-model="tuesutilVessel" validation="required"
												friendly-name="VESSEL" form-name="tuesutilForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="tuesutilYear"
												id="tuesutilVessel_id" name="tuesutilYear_id"
												ng-model="tuesutilYear" friendly-name="YEAR"
												form-name="tuesutilForm"></selectivity>


										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="tuesutilRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="tuesutilData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'ratetues'">
					<form name="salesReportrateteusForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>RATE VS TEUS</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">SAIL START</label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="sailStartDate">
												<input type="text" class="form-control input-sm"
													name="sailStartId" id="sailStartId" ng-model="sailStart"
													placeholder='dd/mm/yyyy' /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SAIL END</label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="sailEndDate">
												<input type="text" class="form-control input-sm"
													name="sailEndId" id="sailEndId" ng-model="sailEnd"
													placeholder='dd/mm/yyyy' /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="portList" property="ratevsteusPol"
												id="ratevsteusPol_id" name="ratevsteusPol_id"
												ng-model="ratevsteusPol" validation="required"
												friendly-name="POL" form-name="salesReportrateteusForm"></selectivity>



										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="portList" property="ratevsteusPod"
												id="ratevsteusPod_id" name="ratevsteusPod_id"
												ng-model="ratevsteusPod" validation="required"
												friendly-name="POD" form-name="salesReportrateteusForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">CUSTOMER</label>
										<div class="col-md-7">
											<selectivity list="customerList"
												property="ratevsteusCustomer" id="ratevsteusCustomer_id"
												name="ratevsteusCustomer_id" ng-model="ratevsteusCustomer"
												friendly-name="CUSTOMER" form-name="salesReportrateteusForm"></selectivity>



										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="ratevsteusRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="ratevstusData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'mloporttoport'">
					<form name="salesReportmloportportForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>MLO AVERAGE PORT TO PORT RATE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">


											<selectivity list="yearList" property="mloporttoportyear"
												id="mloporttoportyear_id" name="mloporttoportyear_id"
												ng-model="mloporttoportyear" validation="required"
												friendly-name="YEAR" form-name="salesReportmloportportForm"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="portList" property="mloporttoporPol"
												id="mloporttoportPol_id" name="mloporttoportPol_id"
												ng-model="mloporttoporPol" validation="required"
												friendly-name="POL" form-name="salesReportmloportportForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="portList" property="mloporttoporPod"
												id="mloporttoportPod_id" name="mloporttoportPod_id"
												ng-model="mloporttoporPod" validation="required"
												friendly-name="POD" form-name="salesReportmloportportForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">CUSTOMER</label>
										<div class="col-md-7">
											<selectivity list="customerList"
												property="mloporttoporCustomer"
												id="mloporttoportCustomer_id"
												name="mloporttoportCustomer_id"
												ng-model="mloporttoporCustomer" friendly-name="CUSTOMER"
												form-name="salesReportmloportportForm"></selectivity>



										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="mloportPortRate()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="mloporttoportData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'porttoport'">
					<form name="salesReportportportForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>AVERAGE PORT TO PORT RATE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="porttoportyear"
												id="porttoportyear_id" name="porttoportyear_id"
												ng-model="porttoportyear" validation="required"
												friendly-name="YEAR" form-name="salesReportportportForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="portList" property="porttoporPol"
												id="porttoportPol_id" name="porttoportPol_id"
												ng-model="porttoporPol" validation="required"
												friendly-name="POL" form-name="salesReportportportForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="portList" property="porttoporPod"
												id="porttoportPod_id" name="porttoportPod_id"
												ng-model="porttoporPod" validation="required"
												friendly-name="POD" form-name="salesReportportportForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">CUSTOMER</label>
										<div class="col-md-7">
											<selectivity list="customerList" property="porttoporCustomer"
												id="porttoporCustomer_id" name="porttoporCustomer_id"
												ng-model="porttoporCustomer" friendly-name="CUSTOMER"
												form-name="salesReportportportForm"></selectivity>



										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showporttopor(salesReportportportForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="porttoportData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>

			</div>

		</div>
	</div>
</div></div>
