<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.border-color {
	border-width: thin;
	border-bottom-style: solid;
	border-left-style: solid;
	border-right-style: solid;
	border-left-color: rgb(209, 208, 208);
	border-right-color: rgb(209, 208, 208);
	border-bottom-color: rgb(209, 208, 208);
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Fin Year</label>
								<div class="col-md-7">
									<select class="form-control input-sm"
										ng-model="bunkerreportData.finYear"
										ng-options="yr.id as yr.text for yr in finYearList"
										name="FinYear" friendly-name="FinYear" validation="required">
										<option value="">Select</option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Bunker Type</label>
								<div class="col-md-7">
									<select class="form-control input-sm"
										ng-model="bunkerreportData.bunkerType"
										ng-options="yr.id as yr.text for yr in bunkerTypeList"
										name="BunkerType" friendly-name="Bunker Type" validation="required">
										<option value="">Select</option>
									</select>
								</div>
							</div>
						</fieldset>
					</div>
 
 					</div>
 					
				<div class="form-actions">
					<div class="row">
						<button class="btn btn-success"
							ng-click="viewReport(bunkerreportData)">
							<i class="fa fa-search"></i> View Report
						</button>
						<a id="forQty" stype="display:none"
						href="filePath/RegionWiseBunker-Qty.xlsx"
						download="RegionWiseBunker-Qty.xlsx"></a>
						<button class="btn btn-primary" ng-click="exportExcelForQty()">
            								<i class="fa fa-search"></i>Export Excel For-Qty
           							</button>
           							<a id="forAmt" stype="display:none"
						href="filePath/RegionWiseBunker-Amt.xlsx"
						download="RegionWiseBunker-Amt.xlsx"></a>
           							<button class="btn btn-primary" ng-click="exportExcelForUSD()">
            								<i class="fa fa-search"></i>Export Excel For-Amt
           							</button>
					</div>
				</div>
				<div ng-if="rowCollection.length > 0" class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<h3>Region Wise Bunker Report - QTY</h3>
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_6">REGION</th>
								<th class="width_6">JAN</th>
								<th class="width_6">FEB</th>
								<th class="width_6">MAR</th>
								<th class="width_6">APR</th>
								<th class="width_6">MAY</th>
								<th class="width_6">JUN</th>
								<th class="width_6">JUL</th>
								<th class="width_6">AUG</th>
								<th class="width_6">SEP</th>
								<th class="width_6">OCT</th>
								<th class="width_6">NOV</th>
								<th class="width_6">DEC</th>
								<th class="width_6">TOTAL</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-repeat="reportObj in displayedCollection">
									<td>{{reportObj.company}}</td>
								<td>{{reportObj.jan | number : 4}}</td>
								<td>{{reportObj.feb | number : 4}}</td>
								<td>{{reportObj.mar | number : 4}}</td>
								<td>{{reportObj.apr | number : 4}}</td>
								<td>{{reportObj.may | number : 4}}</td>
								<td>{{reportObj.jun | number : 4}}</td>
								<td>{{reportObj.jul | number : 4}}</td>
								<td>{{reportObj.aug | number : 4}}</td>
								<td>{{reportObj.sep | number : 4}}</td>
								<td>{{reportObj.oct | number : 4}}</td>
								<td>{{reportObj.nov | number : 4}}</td>
								<td>{{reportObj.dec | number : 4}}</td>
								<td>{{reportObj.total | number : 4}}</td>
							</tr>
						</tbody>
					</table>
				</div>
				
					<div ng-if="rowCollection1.length > 0" class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
					st-table="displayedCollection1" st-safe-src="rowCollection1">
					<h3>Region Wise Bunker Report - AMOUNT (USD)</h3>
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_6">REGION</th>
								<th class="width_6">JAN</th>
								<th class="width_6">FEB</th>
								<th class="width_6">MAR</th>
								<th class="width_6">APR</th>
								<th class="width_6">MAY</th>
								<th class="width_6">JUN</th>
								<th class="width_6">JUL</th>
								<th class="width_6">AUG</th>
								<th class="width_6">SEP</th>
								<th class="width_6">OCT</th>
								<th class="width_6">NOV</th>
								<th class="width_6">DEC</th>
								<th class="width_6">TOTAL</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-repeat="reportObj in displayedCollection1">
								<td>{{reportObj.company}}</td>
								<td>{{reportObj.jan | number : 2 }}</td>
								<td>{{reportObj.feb | number : 2}}</td>
								<td>{{reportObj.mar | number : 2}}</td>
								<td>{{reportObj.apr | number : 2}}</td>
								<td>{{reportObj.may | number : 2}}</td>
								<td>{{reportObj.jun | number : 2}}</td>
								<td>{{reportObj.jul | number : 2}}</td>
								<td>{{reportObj.aug | number : 2}}</td>
								<td>{{reportObj.sep | number : 2}}</td>
								<td>{{reportObj.oct | number : 2}}</td>
								<td>{{reportObj.nov | number : 2}}</td>
								<td>{{reportObj.dec | number : 2}}</td>
								<td>{{reportObj.total | number : 2}}</td>
							</tr>
						</tbody>
					</table>
				</div>
			</form>
		</div>
	</div>
</div>
