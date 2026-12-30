<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 
 
    <div class="panel-body" >
     <form class="form-horizontal" name="bunkerRequestAddForm" >
     <div class="row" style="border:0px solid Red" >
     <div class=" col-lg-12" style="border:0px solid Red">
     <div class="col-lg-4" style="border:0px solid Red">
     
     <!--  label for  RequisitionDate --> 
     
   
	        
	        
      <div class="form-group" style="border:0px solid Red">
      <div class="col-md-4" style="border:0px solid Red; text-align:right">
	        <label class="control-label" style="border:0px solid Red; text-align:right">
	         Requisition Date  
	       
	        </label>
	        </div>
	         <div style="float:left;margin-top:6px;">
		
		
         {{bunkerRequestData.requestDate}}
         
        									 
			</div>
	       </div>
	       
        <!--  label for  Vessel --> 
       <div class="form-group" style="border:0px solid Red">
        <div class="col-md-4" style="border:0px solid Red; text-align:right">
        
          <label class="control-label">
           Vessel
           </label>
      
          </div>
         <div style="float:left;margin-top:6px;">
         {{bunkerRequestData.vesselCode}}
         
				</div>
         </div>
              <!--  label for   Port of Supply--> 
     
          <div class="form-group">
            <div class="col-md-4" style="border:0px solid Red; text-align:right">
          <label class="control-label">
           Port of Supply
           <span style="color: red;">*</span>
          </label>
    
          </div>
          <div style="float:left;margin-top:5px;">
         
          {{bunkerRequestData.portofSupply}}
          </div>
         </div>
         
          
      			    
          <!--  label for   Current Vessel Position-->          
          <div class="form-group">
            <div class="col-md-4" style="border:0px solid Red; text-align:right">
          <label class="control-label">
           Current Vessel Position
         
          </label>
         </div>
          <div style="float:left;margin-top:6px;">
          {{bunkerRequestData.currentVesselPosition}}
          </div>
         </div>
          
          
         
         
      
	       
	       
	   
         
        
         
         
         
     
     </div>
     
     <!-- 2ndDivvvvvvv -->
     
        <div class="col-lg-4" style="border:0px solid Green;">
     
         
             <!--  label for   Required Date --> 
          <div class="form-group">
          <div class="col-md-4" style="border:0px solid Red; text-align:right">
	        <label class="control-label">
	         Required Date
	        
	        </label>
	        </div>	        
	         <div style="float:left;margin-top:6px;">
		{{bunkerRequestData.requiredDate}}
         
        </div>	
			</div>
	      
	       
	        <!--  label for  Vessel Type-->    
                     <div class="form-group">
                      <div class="col-md-4" style="border:0px solid Red; text-align:right">
       					 <label class="control-label" >Vessel Type
         
       				 	</label>
       				 	</div>
      		 			 <div style="float:left;margin-top:6px;">
        			 	{{bunkerRequestData.vesselType}}
       					 </div>
      			    </div>
      			    
      			       
      			     <!--  label for  2-->      
      			    <div class="form-group">
      			    <div class="col-md-4" style="border:0px solid Red; text-align:right">
       					 <label class="control-label">Supply2
         
       				 	</label></div>
      		 			 <div style="float:left;margin-top:6px;">
       					{{bunkerRequestData.portofSupply1}} </div>
      			    </div>
	      
         
          
         
          <!--  label for  No of Sailing Days Prior Supply-->  
      			     <div class="form-group">
      			       <div class="col-md-4" style="border:0px solid Red; text-align:right">
       					 <label >No of Sailing Days Prior Supply
         
       				 	</label>
       				 	</div>
      		 			 <div style="float:left;margin-top:6px;">
        			 	
        					{{bunkerRequestData.noofSailingDaysPriorSupply}}
       					 </div>
      			    </div>
     
     
     </div>
     
     <!-- End 2div -->
     
     
     <!-- Start 3rd DIV -->
     
       <div class="col-lg-4" style="border:0px solid Green;">
       
       <!--  label for  To-->      
     				<div class="form-group">
     				<div class="col-md-4" style="border:0px solid Red; text-align:right">
       					 <label class="control-label">Required Date To
         
       				 	</label>
       				 	</div>
      		 			<div style="float:left;margin-top:6px;">
		<!-- <input type="date" class="form-control" name="requiredDateTo" ng-model="bunkerRequestData.requiredDateTo" ng-change="dateFromFunction(bunkerRequestData.requiredDateTo)"/> -->
					{{bunkerRequestData.requiredDateTo}}							 
			</div>
      			    </div>
      			    
      			 <!--  label for  Voyage -->           
           <div class="form-group">
              <div class="col-md-4" style="border:0px solid Red; text-align:right">
          <label class="control-label">
           Voyage
           <span style="color: red;">*</span>
          </label>       
          </div>
       			 <div style="float:left;margin-top:6px;">
                   {{bunkerRequestData.voyage}}
                
        
      			  </div>
         </div>
      			    
      			       
      			    
      			    
      			     <div class="form-group">
          <div class="col-md-4" style="border:0px solid Red; text-align:right">
          <label class="control-label">
          Remarks
         
          </label>
        </div>
          <div style="margin-top:2px;">
          {{bunkerRequestData.remarks}}
          </div>
         </div>   
       </div>
      
      
      </div>
       <!-- roww -->
            
      </div>
      
      
  <div class="table-responsive">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_13 text-center">Type</th>
             <th colspan=1 class=" width_10 text-center">ISO Standard</th>
            <th colspan=1 class="width_10 text-center">Quantity (MT)</th>
            <th colspan=1 class=" width_10 text-center">ROB at the time of Requisition (MT)</th>
          </tr>
        </thead>
        <tr>
        <tbody ng-repeat="(trIndex, row) in bunkerRequestData.breqtables" style="border:0px solid red">
		       <tr>
		        <td>{{row.type}}
		      <div class="row"style="border:0px solid red">
		     <input type="hidden"  class="form-control input-sm" name="type" 
			       	     	data-ng-model="row.type" >
		      </div>
		      </td>
		       <td>
		        	<div class="row" style="border:0px solid red">
	            		<div class="col-xs-12">
	            			<selectivity list="isoStandardList" property="row.grade" id="txtGrade"></selectivity>
			       	     	<!-- <input type="text" class="form-control input-sm" name="grade" 
			       	     	data-ng-model="row.grade"  /> -->
	        			</div>
	        		</div>
	        	</td>
	          	<td class="width_10" style="border:0px solid red">
	          		<div class="row" >
	            		<div class="col-xs-12"> 
	         	  			<input type="text" class="form-control input-sm" name="qty" data-ng-model="row.qty"  />
	              		</div>
	              	</div>
	            </td>
	            <td>
	            	<div class="row" >
	            		<div class="col-xs-12" style="border:0px solid red"> 
	         	  			<input type="text" class="form-control input-sm" name="rob" data-ng-model="row.rob" />
	              		</div>
	              	</div>
	            </td>
	          
     		</tr >
      	</tbody>
      </table>      
	</div>    <!-- /table-responsive -->
     <!--Button div start--> 
      <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      		<button class="btn btn-primary" ng-click="confirmbunkerRequest(bunkerRequestData.requestNo)" type="submit">
      		 <i class="fa fa-save"></i> Confirm Bunker Request
      		</button>
       		<button class="btn btn-danger" ng-click="cancelConfirm()" type="submit">
       		<i class="fa fa-close"></i> Cancel
      		</button>
      </div>
     </div>
    </div>
     </form>
    </div>
   </div>
  </div>
 </div>
</div>
