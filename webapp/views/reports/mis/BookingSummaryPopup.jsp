
<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 96%;
	position: absolute;
	top: 3%;
	left: 2%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1">
		<security:authorize access="hasRole('${form_code}_${search}')" var="isSearch" />
		
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
<div class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
 Booking Summary Details
  </div>
<div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
</div>
<div class="col-md-6  p-l-0">
     <c:choose>
      <c:when test="${isSearch}">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:when>
      <c:otherwise>
       <input type="text"  st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:otherwise>
     </c:choose>
    </div>
    </div>
    </div>
</div>
</div>


<div class="wrapper-md">

		<div class="panel-body float-left padding-10" style="width: 100%;">
			 <div class="table-responsive" " border: 2px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							
 							<th class="width_15">Voyage</th>
                             <th class="width_15">POL</th>
 							<th class="width_15">POD</th>
                            <th class="width_15">FPOD</th>
                             <th class="width_15" >CUST</th>
							 <th class="width_15">STACK</th>
 							 <th class="width_15">Slot</th>
 							 	 <th class="width_15">Sub Slot</th>
 							 	  	 <th class="width_15">M20</th>
 							 	  	  	 <th class="width_15">M40</th>
 							 	  	  	  	 <th class="width_15">M45</th>
 							 	  	  	  	 
 							 	  	  	  	  	 <th class="width_15">D20</th>
 							 	  	  	  	  	  	 <th class="width_15">D40</th>
 							 	  	  	  	  	  	  	 <th class="width_15">D45</th>
 							 	  	  	  	  	  	  	  	 <th class="width_15">R20</th>
 							 	  	  	  	  	  	   <th class="width_15">R40</th>
 							 	  	  	  	  	  	  	 <th class="width_15">OOG20</th>  	
 							 	  	  	  	  	  		 <th class="width_15">OOG40</th>	
 							 	  	  	  	  	  		  	 	 <th class="width_15">R120</th>	
 							 	  	  	  	  	  		  	 	  <th class="width_15">R140</th>	
 							 	  	  	  	  	  		  	 	  	  <th class="width_15">Total 20</th>	
 							 	  	  	  	  	  		  	 	  	  <th class="width_15">Total 40</th>	
 							 	  	  	  	  	  		  	 	  	  	  <th class="width_15">Total Teus</th>
 							 	  	  	  	  	  		  	 	  	  	  <th class="width_15">MH40</th>	
 							 	  	  	  	  	  		  	 	  	  	    <th class="width_15">DH40</th>
 							 	  	  	  	  	  		  	 	  	  	      <th class="width_15">RH40</th>
 							 	  	  	  	  	  		  	 	  	  	        <th class="width_15">D120</th>
 							 	  	  	  	  	  		  	 	  	  	          <th class="width_15">D140</th>
 							 	  	  	  	  	  		  	 	  	  	            <th class="width_15">MI20</th>
 							 	  	  	  	  	  		  	 	  	  	              <th class="width_15">MI40</th>
 							 	  	  	  	  	  		  	 	  	  	                <th class="width_15">FL20</th>
 							 	  	  	  	  	  		  	 	  	  	                  <th class="width_15">FL40</th>
 							 	  	  	  	  	  		  	 	  	  	                <th class="width_15">WEIGHT</th>
 							 	  	  	  	  	  		  	 	  	  	                  <th class="width_15">OOG SL</th>
 							 	  	  	  	  	  		  	 	  	  	                    <th class="width_15">Remarks</th>
 							 	  	  	  	  	  		  	 	  	  	                      <th class="width_15">Ex Voyage</th>
 							 	  	  	  	  	  		  	 	  	  	                                <th class="width_15">WO_NO	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                
 							 	  	  	  	  	  		  	 	  	  	                                
 							 	  	  	  	  	  		  	 	  	  	                                     <th class="width_15">51_20	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                          <th class="width_15">51_40	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                               <th class="width_15">IMCharge	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                                    <th class="width_15">INVOICETO	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                                         <th class="width_15">SHIPMENT	</th> 	
 							 	  	  	  	  	  		  	 	  	  	                                                              <th class="width_15">TOTAL EMPTY		</th> 
 							 	  	  	  	  	  		  	 	  	  	                                                              
 							 	  	  	  	  	  		  	 	  	  	                                                               <th class="width_15">TOTAL REFER			</th>
 							 	  	  	  	  	  		  	 	  	  	                                                                <th class="width_15">TOTAL OOGSLOT			</th>
 							 	  	  	  	  	  		  	 	  	  	                                                                 <th class="width_15">TOTAL EMPTY MOVES			</th>
 							 	  	  	  	  	  		  	 	  	  	                                                                  <th class="width_15">TOTAL LADEN MOVES			</th>
 							 	  	  	  	  	  		  	 	  	  	                                  <th class="width_15">TOTAL  MOVES			</th>
 							 	  	  	  	  	  		  	 	  	  	                                              
 							 	  	  	  	  	  		  	 	  	  	                                                                  	
 							 	  	  	  	  	  		  	 	  	  	                                                              		 	  	  	  	  	  	  	  	 
<!-- <th class="width_18">Created Date</th> -->
							</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection1">
	
						

							<td class="sorting" data-toggle="tooltip"
												title="{{item.cmsCode}}">{{item.voyageNo}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.status}}">{{item.pol}}</td>
                           
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pol}}">{{item.pod}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pod}}">{{item.fpod}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.vessel}}">{{item.mloShortName}}</td>
                                   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.fpod}}</td>
                                    <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.stack}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.slotshortName}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.subslotShortName}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.m20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.m40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.m45}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.d20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.d40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.d45}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.r20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.r40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.oog20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.oog40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.ri20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.ri40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.total20}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.total40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.mh40}}</td>
												 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.dh40}}</td> 
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.rh40}}</td>
															<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.di20}}</td>
															<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.di40}}</td>
															<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.mi20}}</td>
															<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.mi40}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.flexi_20}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.flexi_40}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.weight}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.oogsl}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.remarks}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.exvoyage}}</td>
											
													<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.wo}}</td>
														<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.im51_20}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.im51_40}}</td>
														<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.imCharge}}</td>
														<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.invoiceTo}}</td>
																	<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.shipment}}</td>
																	<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totalEmpty}}</td>
																	<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totalRefer}}</td>

<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totaloogSlot}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totalEmptyMoves}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totalLatentMoves}}</td>
												<td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.totalMoves}}</td>
											
										
												
													
												
												
												
						     <!--   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.created_date}}</td> -->
						</tr>
                     </tbody>
				</table>
			</div> 
			
		</div>
		<br>
		<br>
	<div class="model-footer" style="padding-left:46%;padding-top:29%">
<button class="btn btn-danger" ng-click="closeUpload()"><i class="fa fa-close"></i>Cancel</button>
		</div> 
		
		<!-- end widget content -->
	</div>

</div>

</div>
