<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.panel-default .panel-heading {
	background-color: #edf2f8 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel 
							<span style="color: red;">*</span>
							</label>
							<div class="col-md-6 inputGroupContainer">
								<selectivity list="vesselList"
									property="rowCrewCollection.vessel" id="vessel_id"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Period/Year
							<span style="color: red;">*</span>
							</label>
							<div class="col-md-3">
								<selectivity list="periodList" property="rowCrewCollection.period" object="monthobj"
													id="period" name="period" ng-model="rowCrewCollection.period"
													friendly-name="Period" ></selectivity>
<!-- 								<input type="text" class="form-control input-sm input-remarks" -->
<!-- 									name="period" id="period{{trIndex}}" -->
<!-- 									ng-model="rowCrewCollection.period" /> -->

							</div>
							<div class="col-md-1" style="margin-top: 1%;">/</div>
							<div class="col-md-3">
							<selectivity list="yearList" property="rowCrewCollection.yearCrew"
													id="year" name="year" ng-model="rowCrewCollection.yearCrew"
													friendly-name="Period" ></selectivity>
<!-- 								<input type="text" class="form-control input-sm input-remarks" -->
<!-- 									name="yearCrew" id="yearCrew{{trIndex}}" -->
<!-- 									ng-model="rowCrewCollection.yearCrew" /> -->

							</div>
						</div>
					</fieldset>
				</div>



			</div>


			<div align="center" class="form-actions">
				<div class="row text-center">
					<div class="col-md-12 ">

						<security:authorize access="hasRole('${form_code}_${search}')">
							<button class="btn btn-success" type="button"
								data-ng-click="getRemitList();">
								<i class="fa fa-search"></i> Search
							</button>
						</security:authorize>

						<security:authorize access="hasRole('${form_code}_${export}')">
							<!--        <div id="exportXl">  -->
							<button class="btn btn-primary" id="exportXl" type="button"
								class="btn btn-success"
								ng-click="checkalert(rowCrewCollection);">
								<i class="fa fa-export"></i> Export Excel
							</button>
							<!--        <a id="RemittanceReportExportLink"  -->
							<!--         href="" download></a>  -->

						</security:authorize>
						<!--        -->
						<%-- 						<security:authorize access="hasRole('${form_code}_${export}')"> --%>
						<!-- 							<button  id="exportXl" class="btn btn-sm btn-primary" -->
						<!-- 								ng-click="crewRemitExport(rowCrewCollection);"> -->
						<!-- 								<span class="fa fa-download">Export</span> -->
						<!-- 							</button> -->
						<%-- 						</security:authorize> --%>

						<button data-ng-click="resetRemit();" type="button"
							class="btn btn-info" tooltip="Reset">
							<i class="fa fa-undo"></i> Reset
						</button>
<!-- 						<div class="excel"></div> -->
					</div>
				</div>
			</div>

		</div>
	</div>

	<!-- <div class="wrapper-md"> -->
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list  font-bold">

			<%@include file="/views/layout/panel-header.jsp"%>
		</div>

		<div class="panel-body float-left padding-0">
			<div class="table-responsive">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_3 sorting" ng-show="true" st-sort="vessel">Vessel</th>
							<th class="width_3 sorting" ng-show="true" st-sort="dateCrew1">Allot Start Date</th>
							<th class="width_3 sorting" ng-show="true" st-sort="period">Period/Year</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="crewRemittance in displayedCollection">
							<td><a
								href="#/Danaos/crewRemittanceView/{{crewRemittance.vesselCode}}/{{crewRemittance.period}}/{{crewRemittance.yearCrew}}/{{crewRemittance.vessel}}/{{crewRemittance.dateCrew}}">
									<span tooltip="{{crewRemittance.vessel}}"
									class="tool-tip-span font-blue">{{crewRemittance.vessel}}</span>
							</a></td>
							<td><span class="tool-tip-span">{{crewRemittance.dateCrew}}</span>
							</td>
							<td><span class="tool-tip-span">{{crewRemittance.period}}
									/ {{crewRemittance.yearCrew}}</span></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
