<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<div class="panel-body">
				<form class="form-horizontal">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"><b>CUSTOMER:</b></label>
									<div class="col-md-8">
										<label class="col-md-12 control-label text-left">{{mloname}}</label>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</form>
				<div class="table-responsive "
					ng-repeat="quot in data.lMLOWiseQuotationBean">

					<table
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid">

						<thead class="dataTables-Main-Head">
							<tr class="active">
								<th>Quotation No</th>
								<th>Issue Date</th>
								<th colspan=2>Customer</th>
								<th>Currency</th>
								<th>Quotation Type</th>
								<th>Vessel</th>
								<th>Voyage</th>
							</tr>

						</thead>
						<tr ng-repeat-start="objTranslationItem in quot.quoObj">

							<td><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span></td>
							<td><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span></td>
							<td colspan=2><span>{{objTranslationItem.mloCode}}</span>
							<br>
							<span>{{objTranslationItem.address}}</span>
							</td>
							<td><span class="tool-tip-span">USD</span></td>

							<td><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
							</td>

							<td><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
							</td>

							<td><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
							</td>

						</tr>
						<tr
							ng-repeat-start="objTranstableItem in objTranslationItem.charges">
							<td colspan=7></td>
						</tr>
						<tr style="background: rgb(202, 187, 187)"
							ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
							<th>Terms of Shipment</th>
							<th>SERVICE</th>
							<th>FROM PORT</th>
							<th>TO PORT</th>
							<th>PAYER</th>
							<th>PAYMENT CENTER</th>
							<th>VALID FROM</th>
							<th>VALID TILL</th>
						</tr>

						<tr>
							<td>{{objTransrowItem.termsofshipment}}</td>
							<td>{{objTransrowItem.sectorName}}</td>
							<td>{{objTransrowItem.pol}}</td>
							<td>{{objTransrowItem.pod}}</td>
							<td>{{objTransrowItem.payerCode}} <br> <span>{{objTransrowItem.address}}</span></td>
							<td>{{objTransrowItem.payment}}</td>
							<td><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
							</td>
							<td><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
							</td>
						</tr>


						<tr class="active">
							<th colspan=2>TYPE OF CHARGES</th>
							<th>M20</th>
							<th>M40</th>
							<th>M45</th>
							<th>D20</th>
							<th>D40</th>
							<th>D45</th>

						</tr>
						<tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
							ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            					objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0">
							<td class="width_20" colspan=2><span class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
							<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span></td>
							<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span></td>
							<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
							</td>
							<td class="width_6"><span class="tool-tip-span">{{
									objTranshandsonItem.D20}}</span></td>
							<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
							</td>
							<td class="width_6"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
							</td>



						</tr>
						<tr ng-repeat-end></tr>
						<tr ng-repeat-end></tr>
						<tr ng-repeat-end></tr>
					</table>
				</div>
				<div class="text-center" ng-show="totalrecords==0">
					<form class="form-horizontal">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<fieldset>
									<div class="form-group">
										<h4>
											<label class="col-md-12 control-label text-center">
												No Record Found</label>
										</h4>

									</div>
								</fieldset>
							</div>
						</div>
					</form>

				</div>
			</div>
			<div class="text-center">
				<button class="btn btn-Info" ng-click="cancel()" type="button">
					Close</button>
			</div>


		</div>
	</div>