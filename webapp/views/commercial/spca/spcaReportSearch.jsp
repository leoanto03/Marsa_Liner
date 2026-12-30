<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="spcaReportForm" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Active Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="vesselList" property="spcaReport.vesselCode"
										id="vesselCode"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Inactive Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="inActiveVesselList"
										property="spcaReport.inActiveVesselCode"
										id="inActiveVesselCode"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="voyageList" property="spcaReport.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Noon Rpt. Dt. <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="spcaReport.noonDate" date-format="DD/MM/YYYY"  id="gmt" form-name="spcaReportForm"
         name="gmt" friendly-name="gmt" validation="required" />
									</div>
								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<br>
				<div class="form-actions">
					<div class="row" id="btnRowDivId">

						<div class="col-md-12">

							<security:authorize access="hasRole('${form_code}_${add}')">

								<button class="btn btn-success" type="submit" tooltip="Add"
									ng-click="addArrData()">
									<i class="fa fa-add"></i> ADD Arr
								</button>
								<button class="btn btn-success" type="submit" tooltip="Add"
									ng-click="addDeptData()">
									<i class="fa fa-add"></i> ADD Dept
								</button>
								
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onSearch(spcaReport)">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									ng-click="exportSpca(spcaReport)">
									<i class="fa fa-download"></i> Export
								</button>
								
								<button class="btn btn-primary" type="button"
									ng-click="exportSpcaNoonReport(spcaReport)">
									<i class="fa fa-download"></i> Noon Report
								</button>
							</security:authorize>

							<!--     <security:authorize access="hasRole('${form_code}_${export}')">
           
             
              <button class="btn  btn-primary" type="button"   ng-click="exportSpcaAvgReport()" >
               <i class="fa fa-download"></i>
               Export Average
              </button>  
                 </security:authorize>  -->


							<button class="btn btn-danger " ng-click="reset();" type="reset">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<div class="wrapper-md" data-ng-if="rowCollection.length !== 0">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>SPCA Report</a></li>
			</ol>
		</div>
		<div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_12">Report Type</th>
								<th class="width_12">Date/Time</th>
								<th class="width_12">GMT</th>
								<th class="width_12">A/D Draft</th>
								<th class="width_12">Port</th>
								<th class="width_12">Country</th>
								<th class="width_12">Dist (N/M)</th>
								<th class="width_12">Speed (ACT)</th>
								<th class="width_12">Speed (TCP)</th>
								<th class="width_12">Per Day Cons</th>
								<th class="width_12">ACT</th>
								<th class="width_12">TCP</th>
								<th class="width_12">No.of Hours</th>
								<th class="width_12">No.of Days</th>
								<th class="width_12">FO Supply</th>
								<th class="width_12">FO Rob</th>
								<th class="width_12">FO (ACT)</th>
								<th class="width_12">FO (TCP)</th>
								<th class="width_12">GO Supply</th>
								<th class="width_12">GO Rob</th>
								<th class="width_12">GO (ACT)</th>
								<th class="width_12">GO (TCP)</th>
								<th class="width_12">NW/NE/SW</th>
								<th class="width_12">Sea</th>
								<th class="width_12">REEFERS A</th>
								<th class="width_12">REEFERS D</th>
								<th class="width_12">REEFERS L</th>
								<th class="width_12">REEFERS T</th>
								<th class="width_12">Cargo A</th>
								<th class="width_12">Cargo D</th>
								<th class="width_12">Cargo L</th>
								<th class="width_12">Cargo T</th>
								<th class="width_12">Undeclared</th>
								<th class="width_12">Action</th>
							</tr>
						</thead>
						<tbody data-ng-repeat="objSpcaReport in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
								<td data-ng-bind="objSpcaReport.reportType"></td>
								<td data-ng-bind="objSpcaReport.eospDeptDatetime"></td>
								<td data-ng-bind="objSpcaReport.gmt"></td>
								<td data-ng-bind="objSpcaReport.adDraft"></td>
								<td data-ng-bind="objSpcaReport.arrivalPort"></td>
								<td data-ng-bind="objSpcaReport.country"></td>
								<td data-ng-bind="objSpcaReport.distanceCover"></td>
								<td data-ng-bind="objSpcaReport.speed"></td>
								<td data-ng-bind="objSpcaReport.tcpSpeed"></td>
								<td data-ng-bind="objSpcaReport.perDayFO"></td>
								<td data-ng-bind="objSpcaReport.act"></td>
								<td data-ng-bind="objSpcaReport.tcp"></td>
								<td data-ng-bind="objSpcaReport.timeACTHrs"></td>
								<td data-ng-bind="objSpcaReport.timeACTDays"></td>
								<td data-ng-bind="objSpcaReport.bunkerFO"></td>
								<td data-ng-bind="objSpcaReport.eospFoDeptRob"></td>

								<td data-ng-bind="objSpcaReport.fuelOilACT"></td>
								<td data-ng-bind="objSpcaReport.fuelOilTCP"></td>
								<td data-ng-bind="objSpcaReport.bunkerGO"></td>
								<td data-ng-bind="objSpcaReport.eospGoDeptRob"></td>

								<td data-ng-bind="objSpcaReport.gasOilACT"></td>
								<td data-ng-bind="objSpcaReport.gasOilTCP"></td>
								<td data-ng-bind="objSpcaReport.windForce"></td>
								<td data-ng-bind="objSpcaReport.seaCondition"></td>
								<td data-ng-bind="objSpcaReport.reeferA"></td>
								<td data-ng-bind="objSpcaReport.reeferD"></td>
								<td data-ng-bind="objSpcaReport.reeferL"></td>

								<td data-ng-bind="objSpcaReport.reeferT"></td>
								<td data-ng-bind="objSpcaReport.cargoWeightA"></td>
								<td data-ng-bind="objSpcaReport.cargoWeightD"></td>

								<td data-ng-bind="objSpcaReport.cargoWeightL"></td>
								<td data-ng-bind="objSpcaReport.cargoWeightT"></td>
								<td data-ng-bind="objSpcaReport.undescCargo"></td>
								<td class="td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRowBtn(objSpcaReport.reportType,objSpcaReport.id)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objSpcaReport.id,$index)"
											></i>
										</span>
									</security:authorize></td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>

</div>


