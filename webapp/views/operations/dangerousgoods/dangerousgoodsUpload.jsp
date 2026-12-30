<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<input type="hidden" id="userId" value="${user.userId}">
<input type="hidden" id="userName" value="${user.username}">
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<style>
.tableFixed {
	overflow-y: scroll;
	table-layout: fixed;
	width: auto;
	height: 700px;
}

#mySpan {
	writing-mode: vertical-lr;
	transform: rotate(180deg);
}

.width_17 {
	width: 19% !important;
}

.custom-color-1 .table-striped>tbody>tr>td {
	border: 1px solid rgba(8, 8, 8, 0.15);
	border-bottom: none;
	color: #1a1a1a;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 12px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.icon-autoscroll-disabled {
	/*   display: inline-block; */
	background-color: rgba(255, 0, 0, 0.57) !important;
}

.strike {
	text-decoration: line-through;
}

.bold {
	font-weight: bold;
}

.red {
	color: red;
}

.has-error {
	color: red;
	background-color: yellow;
}

.orange {
	color: orange;
}

.sticky-col {
	position: sticky;
	position: -webkit-sticky;
	background-color: white;
}

.first-col {
	width: 100px;
	min-width: 100px;
	max-width: 150px;
	left: 0px;
}

.sec-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 85px;
}

.third-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 170px;
}

.fourth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 255px;
}

.fifth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 340px;
}

.sixth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 425px;
}

.barchart_container {
	box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
	transition: 0.3s;
	width: 100%;
	border-radius: 9px;
}

.barchart_container:hover {
	box-shadow: 0 10px 16px 0 rgba(0, 0, 0, 0.2);
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"
		st-persist="itSupportTable" st-table="displayedCollection"
		st-safe-src="rowCollection">
		
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form ">
				<div class="panel panel-default panel-default-form ">
					<%@include file="/views/layout/panel-header-form.jsp"%>
					<div class="panel-body">
						<form name="dgStatsForm" method="post" class="form-horizontal"
							novalidate>

							<div class="col-sm-12 col-md-12 col-lg-12"
								style="margin-bottom: 35px;padding-top: 1%;">


								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #0ca918; text-align: center; font-size: 35px;"
										class="ng-binding"
										ng-click="countPopup('Opened',dgstats.opencnt,dgstats.year,dgstats.month)">{{dgstats.opencnt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Open
										Tickets</h2>
								</div>

								<!-- Count for Special cases sent to Commercial Team -->
								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: -17%; margin-top: 8%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: darkred; text-align: center; font-size: 35px;"
										class="ng-binding"
										ng-click="countPopup('Pending Approval',dgstats.poacnt,dgstats.year,dgstats.month)">{{dgstats.poacnt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Pending
										for Owner's approval Tickets</h2>
								</div>
								
								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #ff0abf; text-align: center; font-size: 35px;"
										class="ng-binding"
										ng-click="countPopup('Approved',dgstats.aprcnt,dgstats.year,dgstats.month)">{{dgstats.aprcnt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Approved
										Tickets</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #ff0abf; text-align: center; font-size: 35px;"
										class="ng-binding"
										ng-click="countPopup('Rejected',dgstats.rejcnt,dgstats.year,dgstats.month)">{{dgstats.rejcnt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Rejected
										Tickets</h2>
								</div>

								<div style="border-left: 1px solid #bebebe; height: 100px; position: absolute; left: 50%; top: 15px;"></div>
								<div style="border-left: 1px solid #bebebe; height: 100px; position: absolute; left: 50%; top: 145px;"></div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="font-size: 17px; margin-top: 14px; font-weight: bold;">
									<span id="mySpan" style="margin-top: 75%;"> Statistics </span>
								</div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="text-align: center;">
									<h2
										style="margin-top: 27px; font-weight: 500; color: #ff8115; text-align: center; font-size: 22px;"
										class="ng-binding"
										ng-click="countPopup('Pending',dgstats.pendcnt,dgstats.year,dgstats.month)">
										<i class="fa fa-clock-o" aria-hidden="true"></i>
										{{dgstats.pendcnt}}
									</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: bold; color: #ff8115; text-align: center; font-size: 12px;">Pending
										Tickets</h2>
								</div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="text-align: center;">
									<h2
										style="margin-top: 27px; font-weight: 500; color: #ff8115; text-align: center; font-size: 22px;"
										class="ng-binding"
										ng-click="countPopup('Follow',dgstats.folupcnt,dgstats.year,dgstats.month)">
										<i class="fa fa-clock-o" aria-hidden="true"></i>
										{{dgstats.folupcnt}}
									</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: bold; color: #ff8115; text-align: center; font-size: 12px;">Following
										Tickets</h2>
								</div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="text-align: center;">
									<h2
										style="margin-top: 27px; font-weight: 500; color: #0ca918; text-align: center; font-size: 22px;"
										class="ng-binding"
										ng-click="countPopup('ALL',dgstats.tot,dgstats.year,dgstats.month)">
										<i class="fa fa-clock-o" aria-hidden="true"></i>
										{{dgstats.tot}}
									</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: bold; color: #0ca918; text-align: center; font-size: 12px;">Total
										Tickets</h2>
								</div>


								<div class="col-sm-1 col-md-1 col-lg-1"
									style="margin-left: 66.8%; text-align: center; margin-top: -57px;">
									<h2
										style="margin-top: 27px; font-weight: 500; color: #0ca918; text-align: center; font-size: 22px;"
										class="ng-binding"
										ng-click="countPopup('autoClose',dgstats.autocloseCnt,dgstats.year,dgstats.month)">
										<i class="fa fa-clock-o" aria-hidden="true"></i>
										{{dgstats.autocloseCnt}}
									</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: bold; color: #0ca918; text-align: center; font-size: 12px;">Exceeded
										14 days no customer reply</h2>
								</div>
								
								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: -58%; margin-top: -45px;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: darkred; text-align: center; font-size: 35px;"
										class="ng-binding"
										ng-click="countPopup('Approval Received',dgstats.oarcnt,dgstats.year,dgstats.month)">{{dgstats.oarcnt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Owner's Approved Tickets</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2" style="text-align: center; margin-left: -42%; margin-top: -55px">
									<h2
										style="font-weight: 600; color: #db490c; text-align: center; font-size: 20px;"
										class="ng-binding">{{dgstats.splAvgTAT}}</h2>
									<h2
										style="font-weight: 300; color: black; text-align: center; font-size: 18px;">Average
										TAT for Owners Approval</h2>
									
								</div>


								<div class="col-sm-1 col-md-1 col-lg-1"
									style="margin-left: -17%; text-align: center; margin-top: -55px;">
									<h2
										style="margin-top: 20px; font-weight: 500; color: #0ca918; text-align: center; font-size: 28px;"
										class="ng-binding">{{dgstats.avgMailperMonth}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: #000000; text-align: center; font-size: 15px;">Total
										No of emails received for a Period</h2>
								</div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="text-align: center; margin-top: -55px;">
									<h2
										style="margin-top: 20px; font-weight: 500; color: #9aa90c; text-align: center; font-size: 28px;"
										class="ng-binding">{{dgstats.mailpertkt}}</h2>
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: #000000; text-align: center; font-size: 15px;">Avg
										No of Mails Per Ticket</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;margin-left: -1%;margin-top: -8%;">
									<div id="container"></div>
								</div>

							</div>

							<!-- /row -->
							<div class="panel-body">
								<div class=" col-md-12" style="border: 1px;">

									<div class="col-md-3">
										<label class="col-md-2 control-label" style="margin-top: 2%;">
											Year </label>

										<div class="col-md-4">
											<selectivity list="yearList" property="dgstats.year"
												ng-model="dgstats.year" id="year" name="year"
												validation="required" friendly-name="year"
												form-name="dgstatsForm"></selectivity>
										</div>
									</div>

									<div class="col-md-3" style="margin-left: -10%;">
										<label class="col-md-2 control-label" style="margin-top: 2%;">
											Month </label>

										<div class="col-md-7">

											<select id="txtmonth" multiple="multiple"
												name="multiselect[]" ng-model="dgstats.monthobj"
												ng-options="option.id as option.text for option in monthList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in monthList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>

									<div class=" col-md-6">
										<button class="btn btn-success" type="button"
											ng-click="search()">
											<i class="fa fa-search"></i> Search
										</button>

										<button class="btn btn-info" type="button"
											class="btn btn-success" tooltip="Reset"
											ng-click="resetButton()">
											<i class="fa fa-undo"></i> Reset
										</button>
									</div>
									<div class=" col-md-5"
										style="display: flex; justify-content: center; margin-top: -2%; margin-left: 55%;">
										<span style="padding-left: 15%;">Note : Year and Month
											filter applied for Received date of the Mail Subjects</span>
									</div>
								</div>
							</div>
							<div class="row">

								<div class="col-sm-12 col-md-12 col-lg-12"
									style="margin-bottom: 35px;">


									<div class="col-md-6" style="padding-top: 13px;">

										<h2
											style="margin: 0px; margin-top: 8px; font-weight: bold; color: black; text-align: center; font-size: 20px;">No
											of cases exceeding 24 hours</h2>
										<h2
											style="margin-top: 5px; font-weight: bold; color: #db490c; text-align: center; font-size: 20px;"
											class="ng-binding"
											ng-click="countPopup('Exceed',noofexceed24,dgstats.year,dgstats.month)">{{noofexceed24}}</h2>


										<br>
										<br>
										<figure class="highcharts-figurePie">
											<div class="barchart_container">
												<div id="dgAprRejstat"></div>

											</div>

										</figure>
									</div>

									<div ng-if="showavg" class="col-md-6"
										style="padding-top: 13px;">
										<h2
											style="margin: 0px; margin-top: 8px; font-weight: bold; color: black; text-align: center; font-size: 20px;">Average
											TAT for the team</h2>
										<h2
											style="margin-top: 5px; font-weight: bold; color: #db490c; text-align: center; font-size: 20px;"
											class="ng-binding">{{avgtat}}</h2>

										<br>
										<br>

										<h2
											style="margin: 0px; margin-top: 8px; font-weight: bold; color: black; text-align: center; font-size: 20px;">Average
											TAT for the user (approved and rejected combined)</h2>
										<br>
										<div class="table-responsive" style="border: 1px solid #CCC;">
											<table
												class="table table-striped table-hover dataTable no-footer"
												style="width: 100%">
												<thead class="dataTables-Main-Head"
													style="background-color: #F9C987;">
													<tr>
														<th colspan="1" rowspan="1" class="text-left"
															style="font-size: 18px;">SL NO</th>
														<th colspan="1" rowspan="1" class="text-left"
															style="font-size: 18px;">User</th>
														<th colspan="1" rowspan="1" class="text-left"
															style="font-size: 18px;">Status/TAT</th>

													</tr>
												</thead>

												<tbody class="dataTables-Main-Body">

													<tr ng-style="{'background-color': Item.color  }"
														data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="Item in avgtatperUsr">

														<td style="font-size: 18px; color: white;"
															class="sorting font-white" tooltip="{{item.slNo}}">{{$index+1}}</td>
														<td style="font-size: 18px; color: white;"
															class="text-left  ">{{Item.name}}</td>
														<td style="font-size: 18px; color: white;"
															class="text-left  "><span tooltip="{{Item.typec}}"
															class="tool-tip-span font-white" ng-bind="Item.typec">
														</span></td>
													</tr>

												</tbody>

											</table>

										</div>
									</div>
								</div>
							</div>

						</form>
					</div>
				</div>
			</div>
		</div>
	</div>
	</div>