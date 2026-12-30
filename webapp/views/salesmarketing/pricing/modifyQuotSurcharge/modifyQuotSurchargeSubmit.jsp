<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Pricing</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">Modify Quotation Surcharge</a>
    </li>
   </ol> -->
	</div>
	<div class="panel-body">
		<table class="table table-striped b-t b-light">
			<tr>
				<td><b>Surcharge Charges:</b></td>
				<td>{{object.serviceCode}}</td>
				<td><b>POL:</b></td>
				<td>{{object.pol}}</td>
				<td><b>POD:</b></td>
				<td>{{object.pod}}</td>
				<td><b>Valid From:</b></td>
				<td>{{object.validFrom}}</td>
				<td><b>Valid To:</b></td>
				<td>{{object.validTo}}</td>
			</tr>
		</table>

		<th><b>Old Charges:</b></th>
		<table cellspacing="0" cellpadding="0" bordercolor="#808080"
			border="1" bgcolor="#ffffff" style="width: 100%;table-layout: fixed;">
			<tr class="subcolor1" style="background-color: #42a5f5">
				<td class="text-center"style="width: 75%; word-wrap:break-word;" ><span class=bold>QUOTATION_NO</span></td>
				<td class="text-center"><span class=bold>POL</span></td>
				<td class="text-center"><span class=bold>POD</span></td>
				<td class="text-center"><span class=bold>M20</span></td>
				<td class="text-center"><span class=bold>M40</span></td>
				<td class="text-center"><span class=bold>M45</span></td>
				<td class="text-center"><span class=bold>D20</span></td>
				<td class="text-center"><span class=bold>D40</span></td>
				<td class="text-center"><span class=bold>D45</span></td>
			</tr>
			<tbody data-ng-repeat="slotReport in getDefaultList">
				<tr class="">
					<td class='text-center' style ="width:100px; word-wrap:break-word;">{{getDefaultList[$index].quotationNo}}</td>
					<td class='text-center'>{{getDefaultList[$index].pol}}</td>
					<td class='text-center'>{{getDefaultList[$index].pod}}</td>
					<td class='text-center'>{{getDefaultList[$index].m20}}</td>
					<td class='text-center'>{{getDefaultList[$index].m40}}</td>
					<td class='text-center'>{{getDefaultList[$index].m45}}</td>
					<td class='text-center'>{{getDefaultList[$index].d20}}</td>
					<td class='text-center'>{{getDefaultList[$index].d40}}</td>
					<td class='text-center'>{{getDefaultList[$index].d45}}</td>
				</tr>
			</tbody>
		</table>

		<table class="table table-striped b-t b-light"
			ng-show="gridata.length != 0">

			<tr>
				<th><label class="i-checks m-b-none"> <input
						type="checkbox" ng-model="selectAll" id="selectall"
						ng-click="checkAll()"> <i></i>
				</label></th>
				<th>QUOTATION NO</th>
				<th>MLO</th>
				<th>PAYER</th>
				<th>SERVICE</th>
				<th>POL</th>
				<th>POD</th>
				<th>VALID FROM</th>
				<th>VALID TILL</th>
			</tr>
			<tr ng-repeat="(trIndex, obj)  in gridata">
				<td><label class="i-checks m-b-none"> <input
						type="checkbox" ng-model="obj.select" class="case" name="case"
						id="select{{trIndex}}" value="{{trIndex}}"
						ng-click="changeCheckAll()"> <i></i>
				</label></td>
				<td>{{obj.quotationNo}}</td>
				<td>{{obj.mlo}}</td>
				<td>{{obj.payer}}</td>
				<td>{{obj.serviceName}}</td>
				<td>{{obj.pol}}</td>
				<td>{{obj.pod}}</td>
				<td>{{obj.validfromDate}}</td>
				<td>{{obj.validtillDate}}</td>
			</tr>
			<tr>
				<td></td>
				<td colspan="2"> <b>Valid From<b>
				</td>

				<td colspan="2">
					<!-- ng-show="operation == 'insert'" -->

					<div class="input-group input-append date" id="validFromDate">
						<input type="text" class="form-control input-sm" name="validFrom"
							id="validFrom" ng-model="data.validFrom" placeholder='dd/mm/yyyy' />
						<span class="input-group-addon add-on"> <span
							class="glyphicon glyphicon-calendar"></span>
						</span>
					</div>

				</td>
				<td colspan="2" ng-show="operation != 'insert'"></td>
				<td colspan="2"><b>Valid To<b></td>
				<td colspan="2">

					<div class="input-group input-append date" id="validToDate">
						<input type="text" class="form-control input-sm" name="validTo"
							id="validTo" ng-model="data.validTo" placeholder='dd/mm/yyyy' />
						<span class="input-group-addon add-on"> <span
							class="glyphicon glyphicon-calendar"></span>
						</span>
					</div>

				</td>
<!-- 				<td colspan="2">Date Modification</td> -->
<!-- 				<td colspan="2"> -->

<!-- 					<div class="input-group input-append date" id="dateOfModification"> -->
<!-- 					<ng-bs3-datepicker -->
<!-- 										data-ng-model="data.dateOfModification" -->
<!-- 										date-format="DD/MM/YYYY" id="data.dateOfModification" /> -->
<!-- 					</div> -->

<!-- 				</td> -->
				<td><b>Remarks<b></td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.remarks">
						</div>
					</div>
				</td>
			</tr>
		</table>
		<table class="table table-striped b-t b-light"
			ng-show="gridata.length == 0">
			<tr>
				<td class="text-center">There is no quotation for this
					Combinations</td>
			</tr>
			<tr>
			</tr>
		</table>
		<table>
			<td><b>New Charges:</b></td>
			<tr>
				<th>M20</th>
				<th>M40</th>
				<th>M45</th>
				<th>D20</th>
				<th>D40</th>
				<th>D45</th>
			</tr>
			<tr>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.M20"
								ng-keyup="chargescalc(data.M20,data,'M20','M40','M45')">
						</div>
					</div>
				</td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.M40">
						</div>
					</div>
				</td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.M45">
						</div>
					</div>
				</td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.D20"
								ng-keyup="chargescalc(data.D20,data,'D20','D40','D45')">
						</div>
					</div>
				</td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.D40">
						</div>
					</div>
				</td>
				<td>
					<div class="row">
						<div class="col-xs-12">
							<input type="text" class="form-control input-sm text-right"
								ng-model="data.D45">
						</div>
					</div>
				</td>

			</tr>
		</table>
	</div>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<div class="content">
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-click="insert()"
								ng-if="operation == 'insert'" type="button">Insert</button>
							<button class="btn btn-success" ng-click="modify()"
								ng-if="operation == 'modify'" type="button">Modify</button>
							<button class="btn btn-success" ng-click="modifyNew()"
								ng-if="operation == 'modify'" type="button">Modify &
								Create New</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">Close</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>


</div>
</div>
