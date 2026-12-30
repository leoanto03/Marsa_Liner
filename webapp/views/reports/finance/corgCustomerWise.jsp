<script src="js/vendor/angular-chart/Chart.min.js"></script>

<style>
.font-size-10{
font-size: 13px;
width: 68px;
}

#new {
	font-size: 20px !important;
	    margin: 1px 0px 0px 0px;
    color: rgba(23, 38, 129, 0.83);

}

/* #help_cls { */
/* 	position: absolute; */
/* 	margin-left: 9px; */
/* 	height:100% !important; */
/* 	width:3%; */
/* 	left:23%; */
/* } */
.panel-title{
    font-weight: bold;
    font-size:14px !important;
}

/* div.popover fade bottom in{ */
/*     left: 277.516px !important; */
  
/*     width: 94% !important; */
/*     } */
    
    .popover.bottom{
        width: 100% !important;
            max-width: 400px !important;
    margin-left: -2px !important;
    }
    .popover-title{
    text-align:center;
    font-weight:bold;
    }
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="corgForm" role="form">
				<div class="row ">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-2 ">
							<div class="form-group">
								<label class="col-md-4 control-label"> Company <!-- 	<span style="color: red;">*</span> -->
								</label>
								<div class="col-md-8">
									<selectivity list="companyList"
										property="corgReport.companyCode" id="companyCode"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>

						<div class="col-sm-2 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Cust&nbsp;#</label>
									<div class="col-md-8">
										<selectivity list="mloList" property="corgReport.mloCode"
											id="mloCode" object="mloCode"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-2 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Payer </label>
									<div class="col-md-8">
										<selectivity list="customerList"
											property="corgReport.customerCode" id="customerCode"
											object="customerCode"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Year </label>
									<div class="col-md-6 col-sm-push-2 nopadding">
										<selectivity list="yearList" property="corgReport.year"
											id="year"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-5">
							<div class="form-group">
								<div class="col-md-12">
									<label class="col-md-3 control-label">From Week </label>
									<div class="col-md-1 nopadding">
										<selectivity list="weekList" property="corgReport.fromWeek"
											id="week"></selectivity>
									</div>
									<label class="col-md-3 control-label"> To Week </label>
									<div class="col-md-1 nopadding">
										<selectivity list="weekList" property="corgReport.toWeek"
											id="week"></selectivity>
									</div>
									<label class="col-md-4 control-label"> {{weekEndDate}}
									</label>
								</div>

							</div>
						</div>
					</div>
				</div>

				<div class="row ">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>
						<div class="col-sm-2 ">
							<div class="form-group"></div>
						</div>

						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Last </label>
									<div class="col-md-6 col-sm-push-2 nopadding">
										<input type="text" class="form-control input-sm" ng-model="corgReport.totalWeek" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-1 ">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Weeks</label>
									
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4">
							<div class="form-group">
							</div>
						</div>
					</div>
				</div>

				<a id="corgExport" stype="display:none"
					href="filePath/CustomerCard.xls" download="CustomerCard.xls"></a>
			</form>
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" type="submit"
								ng-click="viewCorgReportAsOnDate()">
								<i class="fa fa-search"></i>View
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="viewCorgChart()">
								<i class="fa fa-search"></i>View chart
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="viewAgewiseChart()">
								<i class="fa fa-search"></i>View Agewise chart
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="exportCorgReport()">
								<i class="fa fa-search"></i>Export Excel
							</button>
							<button class="btn btn-success" type="submit"
								ng-click="consolidatedView()">
								<i class="fa fa-search"></i>Consolidated
							</button>
						</security:authorize>
						<!-- <button class="btn btn-primary" type="submit" ng-click="exportCorgReportAsOnDate()">
	       								<i class="fa fa-search"></i>Export As on Date
	       					</button> -->
						<button class="btn btn-info" type="reset" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>

			<div class="panel-body padding-0">
				<!-- <div class="row" ng-if="isChart"> -->
				<br>
				<div class="col-sm-12 col-md-12 col-lg-12"
					ng-show="!isChart && !isChart1">
					<div class="col-sm-1"></div>
					<div class="col-sm-5" ng-if="corgReport.mloCode!=''">
						<label class="col-md-1"><b> MLO:</b></label> <label
							class="col-md-10 control-label"><b>{{corgReport.mloName}}</b></label>
					</div>


					<div class="col-sm-5" ng-if="corgReport.customerCode!=''">
						<fieldset>
							<label class="col-md-1 control-label"><b> Payer:</b></label>
							<div class="col-md-10 form-group form-group-label-left">
								<!-- <label class="col-md-2 col-md-offset-1 control-label  text-left">Payer </label> -->
								<label class="col-md-10 control-label"><b>{{corgReport.payerName}}</b></label>
							</div>

						</fieldset>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3" ng-show="isChart">
					<div class="form-group"
						ng-init="depreciationMethod.valuationType='L'">
						<label class="col-md-2 control-label">Chart</label>
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio" class=""
								name="valuationType" ng-click="checkChartType()" value="L"
								id="chartType" ng-model="corgReport.chartType"> <i></i>
								Line
							</label>
						</div>
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio" class=""
								name="valuationType" ng-click="checkChartType()" value="B"
								id="chartType" ng-model="corgReport.chartType"> <i></i>
								Bar
							</label>
						</div>
					</div>
				</div>
				<div id="chartContainer" ng-show="isChart">

					<canvas id="corgBar" height="400" width="1200"></canvas>
				</div>

				<!-- <canvas id="myChart"></canvas>
		 -->
				<!-- </div> -->

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
					<div class="col-sm-12 col-md-10 col-lg-10">

						<div id="secondChart" ng-show="isChart1"
							style="padding-top: 71px; width: 1000px; height: 600px; margin: 2 auto"></div>
					</div>
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
				</div>


				<div class="table-responsive" ng-if="!consolidated">

					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info"
						ng-if="!isChart && !isChart1">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class=" width_9">Week</th>
								<th class=" width_9">Blw 30</th>
								<th class=" width_9">30 -45</th>
								<th class=" width_9">45 - 60</th>
								<th class=" width_9">Abv 60</th>
								<th class=" width_9">Total</th>
								<th class=" width_9">Remittance</th>
								<th class=" width_9">Actual Payment</th>
								<th class=" width_9">Invoicing</th>
								<th class=" width_9">Weekly</th>
								<th class=" width_9">Advance</th>
								<th class=" width_9">Adjusted Advance</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in rowCollection">
								<td><span tooltip="{{objTranslationItem.week}}"
									class="tool-tip-span" ng-bind="objTranslationItem.week"></span>
								</td>

								<td class="text-right" ng-click="pending(objTranslationItem,0,30,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,31,44,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30to45}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30to45 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,45,59,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co45to60}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co45to60 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,60,999,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co60Plus}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co60Plus | number : 0">
	     </span></a></td>
	      <td class="text-right" ng-click="pending(objTranslationItem,0,9999,'')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.totalAmount}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.totalAmount | number : 0">
	     </span></a></td>
								<td class="text-right">{{objTranslationItem.remittance | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.payment}}</td>
								<td class="text-right">{{objTranslationItem.invoicing | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.weekly | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.advance | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.adjusted_advance | number : 0}}
								</td>
							</tr>
						</tbody>
					</table>
				</div>


				<div class="table-responsive" ng-if="consolidated">

					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info"
						ng-if="!isChart && !isChart1">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="sorting width_9">Week</th>
								<th class="sorting width_9">Blw 30</th>
								<th class="sorting width_9">30 -45</th>
								<th class="sorting width_9">45 - 60</th>
								<th class="sorting width_9">Abv 60</th>
								<th class="sorting width_9">Total</th>
								<th class="sorting width_9">Remittance</th>
								<th class="sorting width_9">Remittance Perma</th>
								<th class="sorting width_9">Remittance Merlion</th>
								<th class="sorting width_9">Actual Payment</th>
								<th class="sorting width_9">Invoicing</th>
								<th class="sorting width_9">Weekly</th>
								<th class="sorting width_9">Advance</th>
								<th class="sorting width_9">Adjusted Advance</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in rowCollection">
								<td><span tooltip="{{objTranslationItem.week}}"
									class="tool-tip-span" ng-bind="objTranslationItem.week"></span>
								</td>
<td class="text-right" ng-click="pending(objTranslationItem,0,30,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,31,44,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co30to45}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co30to45 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,45,59,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co45to60}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co45to60 | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,60,999,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.co60Plus}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.co60Plus | number : 0">
	     </span></a></td>
	     <td class="text-right" ng-click="pending(objTranslationItem,0,9999,'C')" >
								<a href = "">
								<span tooltip="{{objTranslationItem.totalAmount}}" class="tool-tip-span font-black" ng-bind="objTranslationItem.totalAmount | number : 0">
	     </span></a></td>
								<td class="text-right">{{objTranslationItem.remittance | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.remittancePerma | number : 0}}
								</td>
								<td class="text-right">{{objTranslationItem.remittanceMerlin | number : 0}}
								</td>
								<td class="text-right">{{objTranslationItem.payment}}</td>
								<td class="text-right">{{objTranslationItem.invoicing | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.weekly | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.advance | number : 0}}</td>
								<td class="text-right">{{objTranslationItem.adjusted_advance | number : 0}}
								</td>
							</tr>
						</tbody>
					</table>
				</div>
		<div class="col-sm-6 col-md-6 col-lg-6">
		      			<fieldset class="b-a">
		      			<legend class="b-a padding-left-10" style=" font-size: 17px;
    font-family: cursive;">Formula Used</legend>
			     			<div class="form-group">
					          <label class="col-md-12 control-label" style=" font-size: 12px;
    font-family: cursive;">
					       
					         		<p>
					         		1. Actual Payment = Sum(Received Amount * (Receipt Date - Invoice Date)) / Remittance 
					         		<br>
					         		
					         		2.  Weekly        = Invoicing - Remittance
					         		</p>
					         		</label>
							
					 			<div class="col-md-4">	
									<button class="btn btn-primary" type="button"
										ng-click="uploadExchangeRate()">Example
									</button>
								</div>
								
								<div class="col-md-12" ng-show="newtable" style=" font-size: 12px;
    font-family: cursive;">	
									<div class="modal-header">Calculation of actual payment days for payment covering more than 1 invoice			
</div>
						<div class="modal-header"> Remittance:  Received Amount = 225<br>
							
</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed" style=" font-size: 12px;
    font-family: cursive;">
				<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
					class="table table-striped table-hover dataTable no-footer booksfixed">
					<thead class="tr-thead dataTables-Main-Head">
						<tr>
							<th class="text-center">Description</th>
							<th class="text-center">Received Amount</th>
							<th class="text-center">Payment Days</th>
						</tr>
					</thead>
					<tbody class="tr-tbody">
						<tr class="text-right">
							<td class="text-right">Invoice1</td>
							<td class="text-right">100</td>
							<td class="text-right">91</td>
							
							
						</tr>
						<tr class="text-right">
							<td class="text-right">Invoice2</td>
							<td class="text-right">50</td>
							
							<td class="text-right">80</td>
							
						</tr>
						<tr class="text-right">
							<td class="text-right">Invoice3</td>
							<td class="text-right">75</td>
							
							<td class="text-right">59</td>
							
						</tr>
						
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>
<div class="tr-thead dataTables-Main-Head" text-align="center" style="
    margin-left: 125px;
">
<br>
Actual Payment = (100 * 91) + (50 * 80) + (75 * 59) / 225 = 78 Days

               
</div>
								</div>
					       	</div>
					       	
				        </fieldset>
	      			</div>
				

			</div>
		</div>
	</div>