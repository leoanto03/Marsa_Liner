<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.reports.finance">Reports</a></li>
				<li><a x-ui-sref="app.reports.finance">Analytical</a></li>
				<li><a x-ui-sref="app.reports.finance.emptyladenrev">Empty Laden Rev</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="emptyladenrevListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="bl_fromDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="emptyladenrevList.fromDate"
											name="fromDate" id="fromDate"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<select id="txtvessel" multiple="multiple" name="vessel"
										ng-model="emptyladenrevList.vessel"
										ng-options="option.vesselName for option in vesselList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in vesselList"
											value="{{getVesseleOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.vesselName}}"></option>
									</select>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Port Wise / Total</label>
								<div class="col-md-7">
							<selectivity list="portwiseList" id="portwise"
												name="portwise" data-ng-model="emptyladenrevList.portwise"
												property="emptyladenrevList.portwise" object="portwise"
												validation="required" friendly-name="port wise"
												form-name="emptyladenrevListForm" maxlength="50"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
						<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="bl_toDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="emptyladenrevList.toDate"
											name="toDate" id="toDate"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<select id="txtVoyage" multiple="multiple" name="voyage"
										ng-model="emptyladenrevList.voyage"
										ng-options="option.text for option in voyageList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in voyageList"
											value="{{getVoyageOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>

							</div>
							
							<div class="form-group" ng-hide="emptyladenrevList.portwise=='T'">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<select id="txtPol" multiple="multiple" name="pol"
										ng-model="emptyladenrevList.pol"
										ng-options="option.text for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getPolOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>
							</div>
							
						</fieldset>
					
						
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							
								<div class="form-group ">
								<label class="col-md-5 control-label"> Service </label>
								<div class="col-md-7">
									<select id="txtservice" multiple="multiple" name="service"
										ng-model="emptyladenrevList.service"
										ng-options="option.service_name for option in serviceList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in serviceList"
											value="{{getServiceOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.service_name}}"></option>
									</select>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Customer Wise / Total</label>
								<div class="col-md-7">
									<selectivity list="custwiseList" id="custwise"
												name="custwise" data-ng-model="emptyladenrevList.custwise"
												property="emptyladenrevList.custwise" object="custwise"
												validation="required" friendly-name="cust wise"
												form-name="emptyladenrevListForm" maxlength="50"></selectivity>
								</div>
							</div>
							
							<div class="form-group" ng-hide="emptyladenrevList.portwise=='T'">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<select id="txtPod" multiple="multiple" name="pod"
										ng-model="emptyladenrevList.pod"
										ng-options="option.text for option in podList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in podList"
											value="{{getPodOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>
							</div>
							 
						</fieldset>
					</div>
					 
				</div>
				
				 
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">

								<button class="btn btn-success btn-m" type="button"
									tooltip="SEARCH" ng-click="Search(emptyladenrevList)">
									<i class="fa">Search</i>
								</button>
 
								<button id="exportXl" class="btn btn-primary"
									data-ng-click="Export(emptyladenrevList)" type="button">
									<i class="fa fa-print"></i> Export
								</button>
								<a id="tbExcelExport" style="display: none"
									ng-href={{emptyladenrevList.filePath}}
									download={{emptyladenrevList.fileName}}></a>

							 
							  <button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button> 
						</div>
					</div>
				</div>
				
				<div  class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-body float-left padding-0" style="width:100%;">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class=" width_10">SECTOR</th>
								<th class=" width_10">VESSEL</th>
								<th class=" width_6">VOYAGE</th>
								<th class=" width_6">POL</th>
								<th class=" width_6">POD</th>
								<th class=" width_10">CUSTOMER</th>
								<th class=" width_6">LDN TEUS</th>
								<th class=" width_6">LDN REV</th>
								<th class=" width_6">MTY TEUS</th>
								<th class=" width_6">MTY REV</th>
								<th class=" width_6">TOTAL SURCHARGES</th>
								<th class=" width_6">THC</th>
								<th class=" width_6">TOTAL TEUS</th>
								<th class=" width_6">TOTAL REVENUE</th> 
								
							</tr>
						</thead>
					<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objTranslationItem) in displayedCollection">
								
								<td class = "brk">{{objTranslationItem.sector_name}}</td>
								<td >{{objTranslationItem.vessel_name}}</td>
								<td >{{objTranslationItem.voyage_id}}</td>
								<td >{{objTranslationItem.pol}}</td>
								<td >{{objTranslationItem.pod}}</td>
								<td >{{objTranslationItem.customer}}</td>
								<td  class="text-right">{{objTranslationItem.ldnteus | number:2}}</td>
								<td  class="text-right">{{objTranslationItem.ldntotal_of | number:2}}</td>
								<td class="text-right">{{objTranslationItem.mtyteus}}</td>
								<td class="text-right" >{{objTranslationItem.mtytotal_of}}</td>
								<td class="text-right">{{ objTranslationItem.mtytotal_oth  +  objTranslationItem.ldntotal_oth  | number:2 }}</td> <!-- {{objTranslationItem.totalcharges}} -->
								<td class="text-right">{{ objTranslationItem.mtytotal_thc  +  objTranslationItem.ldntotal_thc  | number:2 }}</td>
								<td class="text-right">{{objTranslationItem.totalteus | number:2}}</td>
								<td  class="text-right">{{objTranslationItem.total_rev | number:2}}</td>		
								 </tr>
						</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
			</form>
		</div>

 
	</div>
</div>
