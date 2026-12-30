<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Rate Req</label>
								<div class="col-md-7">
									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot vessel_sel"></div>
								</div>
							</div>
						</fieldset>
					</div>


				</div>
				<div class="pull-right">
					<div class="row">
						<div class="col-md-12 ">
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>



							<button class="btn btn-success" type="button"
								tooltip="EXTEND A QUOTE"
								ng-click="createnewQuote('extendquote')">Search</button>







						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">

		<div class="panel-heading panel-heading-form font-bold"
			ng-show="lQuotationobj.length>0">
			<ol class="breadcrumb padding-left-0">
				<li><a>EXTEND A QUOTE</a></li>
			</ol>
		</div>
		<br>
		<br>
		<div class="">
			<div class="row book-widget-row">
				<div class="text-center">
					<div class="col-sm-12 col-md-4 col-lg-4"></div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="input-group input-append date" id="subValidToDate">
							<input type="text" class="form-control input-sm"
								name="subValidTo" id="subValidTo" ng-model="endDate"
								placeholder='dd/mm/yyyy' /> <span
								class="input-group-addon add-on"> <span
								class="glyphicon glyphicon-calendar"></span>
							</span>
						</div>
					</div>
				</div>
				<button ng-click="saveNewQuot(table)" class="btn btn-sm btn-info"
					type="button">
					<i class="fa fa-plus">Extend</i>
				</button>


			</div>
			<br></br>
			<table class="table table-bordered" width="100%" role="grid">
				<thead class="dataTables-Main-Head">
					<tr class="active ">
						<th colspan=2 class="borderclass">Request No</th>
						<th colspan=1 class="borderclass">Issue Date</th>
						<th colspan=3 class="borderclass">Customer</th>
						<th colspan=1 class="borderclass">Currency</th>
						<th colspan=1 class="borderclass">Quotation Type</th>
						<th colspan=1 class="borderclass">Vessel</th>
						<th colspan=1 class="borderclass">Voyage</th>

					</tr>
				</thead>
				<tr ng-repeat-start="objTranslationItem in lQuotationobj">
					<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
					</td>
					<td colspan=3 class="borderclass"><span>{{objTranslationItem.mloName}},</span>
						<br> <span>{{objTranslationItem.address}}</span></td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">USD</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
					</td>

				</tr>



				<tr
					ng-repeat-start="objTranstableItem in objTranslationItem.charges">
					<td colspan=10 class="borderclass"></td>
				</tr>
				<tr class="active"
					ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
					<th colspan=1 class="borderclass">TERMS OF SHIPMENT</th>
					<th colspan=2 class="borderclass">SERVICE</th>
					<th colspan=1 class="borderclass">FROM PORT</th>
					<th colspan=1 class="borderclass">TO PORT</th>
					<th colspan=2 class="borderclass">PAYER</th>
					<th colspan=1 class="borderclass">VALID FROM</th>
					<th colspan=1 class="borderclass">VALID TILL</th>
					<th colspan=1 class="borderclass">REMARKS</th>


				</tr>
				<tr>
					<td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
					<td colspan=2 class="borderclass">{{objTransrowItem.sectorName}}</td>
					<td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
					<td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
					<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.payerName}},</span>
						<br> <span>{{objTransrowItem.address}}</span></td>
					<!--   <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.payment}}</span>
      </td>  -->
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
					</td>
					<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.remarks}}</span>
					</td>




				</tr>
				<tr class="active">
					<th colspan=4 class="borderclass">TYPE OF CHARGES</th>
					<th class="borderclass">M20</th>
					<th class="borderclass">M40</th>
					<th class="borderclass">M45</th>
					<th class="borderclass">D20</th>
					<th class="borderclass">D40</th>
					<th class="borderclass">D45</th>
				</tr>
				<tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
					ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
					<td class="width_20 borderclass" colspan=4><span
						class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
					</td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
					</td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
					</td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{
							objTranshandsonItem.D20}}</span></td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
					</td>
					<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
					</td>
				</tr>






				<tr ng-repeat-end></tr>
				<tr ng-repeat-end></tr>
				<tr ng-repeat-end></tr>
			</table>

		</div>
	</div>
</div>
