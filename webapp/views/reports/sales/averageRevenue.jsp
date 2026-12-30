<style>
.multiselect {
	width: 244px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Pricing</a></li>
				<li><a>Reports</a></li>
				<li><a>Average Revenue</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="loadingAvgReportForm" role="form">
				<div class="row">
				<div class="form-group" style="text-align: center;padding-left: 41%;">
						<div class="col-md-5">
							<div class="radio radio-inline" style="padding-left: 0px;">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="type" ng-model="loadingAvgReport.method"
									value="N" ng-checked="true" /> <i></i> Quotation
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="type" ng-model="loadingAvgReport.method"
									value="DF" /> <i></i> DF Quotation
								</label>
							</div>
						</div>
					</div>
					<!-- First Column -->
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">SECTOR</label>
							<div class="col-md-8">
								<select id="sectorList_id" multiple name="sectorList_id"
									ng-model="sector"
									ng-options="option.id as option.text for option in sectorList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">POD</label>
							<div class="col-md-8">
								<select id="pod_id" multiple name="pod_id"
									ng-model="pod"
									ng-options="option.id as option.text for option in podList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group" ng-if="loadingAvgReport.method== 'N'">
							<label class="col-md-4 control-label">SLOT</label>
							<div class="col-md-8">
								<selectivity list="slotList" property="loadingAvgReport.slot"
									id="slot_id" name="slot_id" ng-model="loadingAvgReport.slot">
								</selectivity>
							</div>
						</div>
					</div>

					<!-- Second Column -->
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">VOYAGE</label>
							<div class="col-md-8">
								<selectivity list="voyageList" property="loadingAvgReport.voyage"
									id="voyage_id" name="voyage_id" ng-model="loadingAvgReport.voyage">
								</selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">VALID FROM</label>
							<div class="col-md-8">
								<ng-bs3-datepicker ng-model="loadingAvgReport.validFrom" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">VALID TO</label>
							<div class="col-md-8">
								<ng-bs3-datepicker ng-model="loadingAvgReport.validTo" />
							</div>
						</div>
					</div>

					<!-- Third Column -->
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">POL</label>
							<div class="col-md-8">
								<select id="pol_id" multiple name="pol_id"
									ng-model="pol"
									ng-options="option.id as option.text for option in podList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group" ng-if="loadingAvgReport.method== 'N'">
							<label class="col-md-4 control-label">FPOD</label>
							<div class="col-md-8">
								<select id="fpod_id" multiple name="fpod_id"
									ng-model="fpod"
									ng-options="option.id as option.text for option in potList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">BOUND</label>
							<div class="col-md-8">
								<selectivity list="legList" property="loadingAvgReport.bound"
									id="bound" name="bound" ng-model="loadingAvgReport.bound">
								</selectivity>
							</div>
						</div>
					</div>
				</div>
			</form>

			<div class="excelexportdata"></div>
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" type="submit"
								ng-click="viewMonthReport(loadingAvgReport)">
								<i class="fa fa-search"></i>View Report
							</button>

						</security:authorize>

						<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" ng-click="reportexcelexport()">
								Export Excel</button>
						</security:authorize>
				
					</div>
				</div>
			</div>
		</div>
	</div>
</div>


<div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
      <th class="text-center">SECTOR</th>
      <th class="text-center">VOYAGE</th>
      <th class="text-center">POL</th>
							<th class="text-center">POD</th>
							<th class="text-center">FPOD</th>
							<th class="text-center">TEUS</th>
							<th class="text-center">TONNAGE</th>
							<th class="text-center">REVENUE</th>
							<th class="text-center">AVG FRT</th> 
							<th class="text-center">BOUND</th> 
               
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
      <td colspan=1><span class="tool-tip-span">{{objTranslationItem.sector}}</span></td>
      <td colspan=1><span class="tool-tip-span">{{objTranslationItem.voyage}}</span></td>
       <td colspan=1><span class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pod}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.fpod}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.teus}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.tonnage}}</span>
						</td>
						<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.revenue}}</span></td>					
<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.avgfrt}}</span></td>		
						<td colspan=1><span class="tool-tip-span">{{objTranslationItem.bound}}</span>
						</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  
   